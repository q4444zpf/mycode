package com.hbsd._3dsy.st_controller;


import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.google.code.kaptcha.impl.DefaultKaptcha;
import com.google.gson.JsonObject;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.constant.SecurityConstant;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.Query;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.entity.Procourses;
import com.hbsd._3dsy.st.entity.Student;
import com.hbsd._3dsy.st.entity.StudyTerm;
import com.hbsd._3dsy.st.service.IClassService;
import com.hbsd._3dsy.st.service.IProcoursesService;
import com.hbsd._3dsy.st.service.IStudentService;
import com.hbsd._3dsy.st.service.IStudyTermService;
import com.hbsd._3dsy.st.vo.ExpInfo;
import com.hbsd._3dsy.st.vo.UserInfo;
import com.hbsd._3dsy.st.vo.paramVo;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.service.UserService;
import com.hbsd._3dsy.utils.EmailUtil;
import com.hbsd._3dsy.utils.StudentSecurityUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.sf.json.JSONObject;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.*;
import java.util.concurrent.TimeUnit;

import static cn.hutool.json.XMLTokener.entity;

/**
 * <p>
 * 学生信息表 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/student")
@Api(tags = {"学生信息"})
public class StudentController implements BaseController<Student> {

    @Autowired
    IStudentService iStudentService;
    @Autowired
    IClassService iClassService;
    @Autowired
    IProcoursesService iProcoursesService;
    @Autowired
    IStudyTermService iStudyTermService;
    @Autowired
    UserService userService;
    @Resource
    StudentSecurityUtil studentSecurityUtil;

    @Autowired
    SecurityUtil securityUtil;
    @Autowired
    private DefaultKaptcha defaultKaptcha;

    @Autowired
    EmailUtil emailUtil;

    @Autowired
    private StringRedisTemplate redisTemplate;

    /*
    查询全部学生
     */
    @Override
    public ReturnData<IPage<Student>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Student> ipage = iStudentService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<Student>>().ok(ipage);
    }

    @RequestMapping("/defaultKaptcha")
    @ApiOperation(value = "获取验证码", notes = "获取验证码")
    public void defaultKaptcha(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse)
            throws Exception {
        byte[] captchaChallengeAsJpeg = null;
        ByteArrayOutputStream jpegOutputStream = new ByteArrayOutputStream();
        try {
            String createText = defaultKaptcha.createText();
            httpServletRequest.getSession().setAttribute("Code", createText);
            BufferedImage challenge = defaultKaptcha.createImage(createText);
            ImageIO.write(challenge, "jpg", jpegOutputStream);
        } catch (IllegalArgumentException e) {
            httpServletResponse.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
        captchaChallengeAsJpeg = jpegOutputStream.toByteArray();
        httpServletResponse.setHeader("Cache-Control", "no-store");
        httpServletResponse.setHeader("Pragma", "no-cache");
        httpServletResponse.setDateHeader("Expires", 0);
        httpServletResponse.setContentType("image/jpeg");
        ServletOutputStream responseOutputStream = httpServletResponse.getOutputStream();
        responseOutputStream.write(captchaChallengeAsJpeg);
        responseOutputStream.flush();
        responseOutputStream.close();
    }

    /*
    添加学生信息
     */
    @Override
    public ReturnData<Object> add(Student entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        //添加创建人
        if (securityUtil.getCurrUser() != null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        entity.setCreateTime(new Date());
        if (StringUtils.isNotBlank(entity.getPassword())) {
            entity.setPassword(new BCryptPasswordEncoder().encode(entity.getPassword()));
        } else
            entity.setPassword(new BCryptPasswordEncoder().encode("000000"));
        iStudentService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");

    }

    @PostMapping(value = "/reguser")
    @ApiOperation(value = "注册", notes = "注册")
    public ReturnData<Object> reguser(@RequestBody Student entity) {
        //添加创建时间
        QueryWrapper<Student> studentQueryWrapper = new QueryWrapper<Student>();
        studentQueryWrapper.eq("username", entity.getUsername());
        List<Student> students = iStudentService.list(studentQueryWrapper);
        if (students.size() > 0) {
            return new ResultUtil<Object>().setErrorMsg("用户名已存在");
        }
        studentQueryWrapper = new QueryWrapper<Student>();
        studentQueryWrapper.eq("phone", entity.getPhone());
        students = iStudentService.list(studentQueryWrapper);
        if (students.size() > 0) {
            return new ResultUtil<Object>().setErrorMsg("手机号已存在");
        }
        studentQueryWrapper = new QueryWrapper<Student>();
        studentQueryWrapper.eq("sno", entity.getSno());
        students = iStudentService.list(studentQueryWrapper);
        if (students.size() > 0) {
            return new ResultUtil<Object>().setErrorMsg("学号已存在");
        }
        entity.setCreateTime(new Date());
        if (StringUtils.isBlank(entity.getPhoto())) {
            entity.setPhoto("");
        }
        entity.setState(0);
        if (StringUtils.isNotBlank(entity.getPassword())) {
            entity.setPassword(new BCryptPasswordEncoder().encode(entity.getPassword()));
        } else
            entity.setPassword(new BCryptPasswordEncoder().encode("000000"));
        iStudentService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");

    }

    /*
    编辑学生信息
     */
    @Override
    public ReturnData<Object> edit(Student entity, String accessToken) throws Exception {
        iStudentService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除学生信息
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for (String id : ids) {
            iStudentService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取学生信息
     */
    @Override
    public ReturnData<Student> getById(String id) {
        Student entity = iStudentService.getById(id);
        return new ReturnData<Student>().ok(entity);
    }

    @PostMapping(value = "/EditPass")
    @ApiOperation(value = "修改密码", notes = "修改密码")
    public ReturnData<Object> EditPass(@RequestBody Student entity) {
        Student student = iStudentService.getById(entity.getId());
        if (student != null) {
            if (new BCryptPasswordEncoder().matches(entity.getOldPwd(), student.getPassword())) {
                student.setPassword(new BCryptPasswordEncoder().encode(entity.getPassword()));
                iStudentService.updateById(student);
                return new ResultUtil<Object>().setSuccessMsg("修改密码成功");
            } else {
                return new ResultUtil<Object>().setErrorMsg("旧密码不正确");
            }
        } else {
            return new ResultUtil<Object>().setSuccessMsg("用户不存在");
        }
    }

    @PostMapping(value = "/LoginBySno")
    @ApiOperation(value = "学号登录", notes = "学号登录")
    public ReturnData<Object> LoginForYX(@RequestBody String checkUser) throws UnsupportedEncodingException {
        String[] strtmp = checkUser.split("=");
        if (strtmp.length > 1) {
            checkUser = strtmp[1];
            checkUser = URLDecoder.decode(checkUser, "UTF-8");
            JSONObject jsonObject = JSONObject.fromObject(checkUser);
            QueryWrapper<Student> studentQueryWrapper = new QueryWrapper<Student>();
            if (StringUtils.isNotBlank(jsonObject.getString("sno"))) {
                studentQueryWrapper.eq("sno", jsonObject.getString("sno"));
                studentQueryWrapper.eq("state", 1);
                List<Student> students = iStudentService.list(studentQueryWrapper);
                if (students.size() > 0) {
                    Student student = students.get(0);
                    ;
                    if (new BCryptPasswordEncoder().matches(jsonObject.getString("password"), student.getPassword())) {
                        return new ResultUtil<Object>().setData(student);
                    } else {
                        return new ResultUtil<Object>().setErrorMsg("学号或密码不正确");
                    }
                } else {
                    return new ResultUtil<Object>().setErrorMsg("用户不存在");
                }
            } else
                return new ResultUtil<Object>().setErrorMsg("学号不能为空");
        } else
            return new ResultUtil<Object>().setErrorMsg("参数有误");
    }

    @PostMapping(value = "/GetUserbyType")
    @ApiOperation(value = "实验登录根据用户类型查询实体", notes = "实验登录根据用户类型查询实体")
    public ReturnData<Object> getUserByType(@RequestParam String checkUser) throws UnsupportedEncodingException {

        UserInfo userInfo = new UserInfo();
        paramVo info = JSON.parseObject(checkUser, paramVo.class);
        if (info.getUserType().equals("1")) {
            if (StringUtils.isNotBlank(info.getUserId())) {
                Student student = iStudentService.getById(info.getUserId());
                Class class1 = iClassService.getById(student.getClassId());
                userInfo.setId(student.getId());
                userInfo.setUserType(info.getUserType());
                userInfo.setUserName(student.getUsername());
                userInfo.setUserClass(class1.getClassName());
                userInfo.setSex(student.getSex());
                userInfo.setSno(student.getSno());
                userInfo.setRealName(student.getRealname());
                userInfo.setClassName(class1.getClassName());
                return new ResultUtil<Object>().setData(userInfo);
            } else
                return new ResultUtil<Object>().setErrorMsg("学生信息不存在");
        } else {
            if (StringUtils.isNotBlank(info.getUserId())) {
                User user = userService.getById(info.getUserId());
                userInfo.setId(user.getId());
                userInfo.setUserType(info.getUserType());
                userInfo.setUserClass(user.getClassName());
                userInfo.setUserName(user.getUsername());
                userInfo.setRealName(user.getRealName());
                return new ResultUtil<Object>().setData(userInfo);
            } else
                return new ResultUtil<Object>().setErrorMsg("教师信息不存在");
        }
    }

    // --根据id,获取信息
    @RequestMapping(value = "/getByToken/{token}", method = RequestMethod.GET)
    @ApiOperation(value = "通过id获取")
    public ReturnData<Student> getUserInfo(@PathVariable("token") String token) {
        Student student = studentSecurityUtil.getCurrUser();
        return new ReturnData<Student>().ok(student);
    }

    @PostMapping(value = "/SetPass")
    @ApiOperation(value = "重置密码", notes = "重置密码")
    public ReturnData<Object> SetPass(@RequestBody Student entity) {
        Student student = iStudentService.getById(entity.getId());
        student.setPassword(new BCryptPasswordEncoder().encode("000000"));
        iStudentService.updateById(student);
        return new ResultUtil<Object>().setSuccessMsg("重置密码成功");
    }

    @PostMapping(value = "/getStuCurr")
    @ApiOperation(value = "获得学生课程", notes = "获得学生课程")
    public ReturnData<Object> getStuCurr(@RequestBody Student entity) {
        Student student = iStudentService.getById(entity.getId());
        List<String> currIds = new ArrayList<>();
        QueryWrapper<Procourses> queryWrapper = new QueryWrapper<Procourses>();
        queryWrapper.eq("org_id", student.getProId());
        queryWrapper.eq("class_id", student.getClassId());
        queryWrapper.eq("term_id", student.getTeamId());
        queryWrapper.eq("is_compulsory", 1);
        queryWrapper.eq("deleted", 0);
        List<Procourses> procoursesList = iProcoursesService.list(queryWrapper);
        procoursesList.forEach(o -> {
            currIds.add(o.getCurrId());
        });
        QueryWrapper<StudyTerm> queryWrapper1 = new QueryWrapper<StudyTerm>();
        queryWrapper1.eq("org_id", student.getProId());
        queryWrapper1.eq("class_id", student.getClassId());
        queryWrapper1.eq("term_id", student.getTeamId());
        queryWrapper1.eq("stu_id", student.getId());
        queryWrapper1.eq("deleted", 0);
        List<StudyTerm> studyTerms = iStudyTermService.list(queryWrapper1);
        studyTerms.forEach(o -> {
            currIds.add(o.getCurrId());
        });

        return new ResultUtil<Object>().setData(currIds);
    }

    @Override
    public ReturnData<Student> getDetailById(String id) {
        return null;
    }


    @PostMapping(value = "/sendEmail")
    @ApiOperation(value = "发送邮件找回密码", notes = "发送邮件找回密码")
    public ReturnData<Object> sendEmail(@RequestBody Student entity) {
        // 定义验证码字符集
        String codeChars = "0123456789";
        // 使用StringBuilder来拼接验证码
        StringBuilder verificationCode = new StringBuilder();
        // 创建Random对象
        Random random = new Random();
        // 循环生成指定长度的验证码
        for (int i = 0; i < 6; i++) {
            // 从字符集中随机选择一个字符
            char randomChar = codeChars.charAt(random.nextInt(codeChars.length()));
            // 将选定的字符追加到验证码中
            verificationCode.append(randomChar);
        }

        String title = "VR疫情处置演练实训示范平台密码找回";
        String content = "您正在进行密码找回，您的验证码为 " + verificationCode + " ,有效期5分钟,请勿泄露验证码！";
        // 存放缓存
        redisTemplate.opsForValue().set(entity.getEmail(), verificationCode.toString(), 5L, TimeUnit.MINUTES);
        // 发送邮件
        emailUtil.sendMessage(entity.getEmail(), title, content);
        return new ResultUtil<Object>().setData("ok");
    }


    @PostMapping(value = "/editPassByEmail")
    @ApiOperation(value = "根据邮箱修改密码", notes = "根据邮箱修改密码")
    public ReturnData<Object> editPassByEmail(@RequestBody Student entity) {
        QueryWrapper<Student> wrapper = new QueryWrapper<>();
        wrapper.eq("email", entity.getEmail());
        wrapper.eq("deleted", 0);
        List<Student> students = iStudentService.list(wrapper);
        Student student = null;
        if (students != null && students.size() > 0) {
            student = students.get(0);
        }
        if (student != null) {
            String verCode = redisTemplate.opsForValue().get(entity.getEmail());
            if (verCode == null) {
                return new ResultUtil<Object>().setErrorMsg("验证码失效");
            } else if (verCode.equals(entity.getCode())) {
                student.setPassword(new BCryptPasswordEncoder().encode(entity.getRePwd()));
                iStudentService.updateById(student);
                return new ResultUtil<Object>().setSuccessMsg("修改密码成功");
            } else {
                return new ResultUtil<Object>().setErrorMsg("验证码失效");
            }
        } else {
            return new ResultUtil<Object>().setErrorMsg("未查询到email邮箱对应的账号，请联系管理员");
        }
    }


    @PostMapping(value = "/editphoto")
    @ApiOperation(value = "修改头像", notes = "修改头像")
    public ReturnData<Object> editphoto(Student entity, String accessToken) throws Exception {
        if (StringUtils.isBlank(entity.getPhoto())) {
            return new ReturnData<Object>().error("请先上传头像");
        }
        Student s = iStudentService.getById(entity.getId());
        s.setPhoto(entity.getPhoto());
        iStudentService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("头像修改成功");
    }

}
