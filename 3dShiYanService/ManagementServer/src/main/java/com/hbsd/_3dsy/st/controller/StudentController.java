package com.hbsd._3dsy.st.controller;


import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.google.code.kaptcha.impl.DefaultKaptcha;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ParseExcelUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.*;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.mapper.ExperVideoMapper;
import com.hbsd._3dsy.st.mapper.StudentMapper;
import com.hbsd._3dsy.st.service.IExperVideoService;
import com.hbsd._3dsy.st.service.IStudentService;
import com.hbsd._3dsy.st.service.ITermService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.*;

/**
 * <p>
 * 学生信息表 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/server/student")
@Api(tags = {"学生信息"})
public class StudentController implements BaseController<Student> {

    @Autowired
    IStudentService iStudentService;

    @Autowired
    ITermService iTermService;
    @Resource
    ExperVideoMapper experVideoMapper;

    @Resource
    StudentMapper studentMapper;

    @Autowired
    private DefaultKaptcha defaultKaptcha;


    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部学生
     */
    @Override
    @LogRecord(name = "学生信息--查看分页", type = "")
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
    @LogRecord(name = "学生信息--添加", type = "")
    public ReturnData<Object> add(Student entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        if (iStudentService.getStudentByUserName(entity.getUsername()) != null) {
            return new ReturnData<Object>().error("该登陆账号已被注册");
        }

        if (StringUtils.isNotBlank(entity.getEmail().trim())) {
            long find = iStudentService.list(new QueryWrapper<Student>().eq("email", entity.getEmail().trim())).stream().count();
            if (find > 0) {
                return new ReturnData<Object>().error("邮箱" + entity.getEmail().trim() + "已被注册");
            }
        }

        //添加创建人
        if (securityUtil.getCurrUser() != null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        if (StringUtils.isBlank(entity.getPhoto())) {
            entity.setPhoto("");
        }
        entity.setCreateTime(new Date());
        entity.setPassword(new BCryptPasswordEncoder().encode("000000"));
        iStudentService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");

    }

    /*
    编辑学生信息
     */
    @Override
    @LogRecord(name = "学生信息--修改", type = "")
    public ReturnData<Object> edit(Student entity, String accessToken) throws Exception {
        iStudentService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除学生信息
     */
    @Override
    @LogRecord(name = "学生信息--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for (String id : ids) {
            iStudentService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }


    /*
    通过多个id，批量删除学生信息
     */
    @LogRecord(name = "学生信息--批量删除", type = "")
    @GetMapping(value = "/removeMore")
    @ApiOperation(value = "批量删除", notes = "批量删除")
    public ReturnData<Object> removeMore(@RequestParam Map<String, String> searchVo) {
        String ids = searchVo.get("ids");
        List<String> idsArr = new ArrayList<>();
        if (ids != null) {
            idsArr = Arrays.asList(ids.split(","));
        }
        for (String id : idsArr) {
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
        student.setPassword(new BCryptPasswordEncoder().encode(student.getPassword()));
        iStudentService.updateById(student);
        return new ResultUtil<Object>().setSuccessMsg("修改密码成功");
    }

    @PostMapping(value = "/SetPass")
    @ApiOperation(value = "重置密码", notes = "重置密码")
    public ReturnData<Object> SetPass(@RequestBody Student entity) {
        Student student = iStudentService.getById(entity.getId());
        if (student != null) {
            student.setPassword(new BCryptPasswordEncoder().encode("000000"));
            iStudentService.updateById(student);
            return new ResultUtil<Object>().setSuccessMsg("重置密码成功");
        } else {
            return new ResultUtil<Object>().setErrorMsg("用户不存在");
        }
    }

    @PostMapping(value = "/setStateForOPen")
    @ApiOperation(value = "开启", notes = "开启")
    public ReturnData<Object> setStateForOPen(@RequestBody Student student) {
        student.setState(1);
        iStudentService.updateById(student);
        return new ResultUtil<Object>().setSuccessMsg("开启成功");
    }

    @PostMapping(value = "/setStateForDisable")
    @ApiOperation(value = "禁用", notes = "禁用")
    public ReturnData<Object> setStateForDisable(@RequestBody Student student) {
        student.setState(0);
        iStudentService.updateById(student);
        return new ResultUtil<Object>().setSuccessMsg("禁用成功");
    }

    @PostMapping(value = "/setVodieState")
    @ApiOperation(value = "观摩状态的修改", notes = "观摩状态的修改")
    public ReturnData<Object> setVodieState(@RequestBody Student student) {
        if (student.getVedioState() == 1) {
            QueryWrapper<Student> studentQueryWrapper = new QueryWrapper<Student>();
            studentQueryWrapper.eq("vedio_state", 1);
            studentQueryWrapper.eq("state", 1);
            List<Student> students = iStudentService.list(studentQueryWrapper);
            if (students.size() > 0) {
                return new ResultUtil<Object>().setErrorMsg("当前正有公共观摩对象，请先关闭当前观摩对象，再开启新的观摩对象");
            }
        }
        student.setVedioState(student.getVedioState());
        iStudentService.updateById(student);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");

    }

    @PostMapping(value = "/getLoginList")
    @ApiOperation(value = "获取实验在线列表", notes = "获取实验在线列表")
    public ReturnData<Object> getLoginList(@RequestBody Student student) {
        QueryWrapper<Student> queryWrapper = new QueryWrapper<Student>();
        queryWrapper.eq("is_login", 1);
        queryWrapper.eq("state", 1);
        queryWrapper.eq("deleted", 0);
        if (StringUtils.isNotBlank(student.getRealname()))
            queryWrapper.eq("realname", student.getRealname());
        List<Student> students = iStudentService.list(queryWrapper);
        return new ResultUtil<Object>().setData(students);
    }

    @PostMapping(value = "/createVideo")
    @ApiOperation(value = "创建", notes = "创建")
    public ReturnData<Object> createVideo(@RequestBody Student student) {
        QueryWrapper<ExperVideo> queryWrapper = new QueryWrapper<ExperVideo>();
        queryWrapper.eq("stu_id", student.getId());
        queryWrapper.eq("deleted", 0);
        List<ExperVideo> experVideos = experVideoMapper.selectList(queryWrapper);
        if (experVideos.size() <= 0) {
            ExperVideo experVideo = new ExperVideo();
            experVideo.setStuId(student.getId());
            experVideo.setState(1);
            experVideo.setCreateUser(securityUtil.getCurrUser().getId());
            experVideo.setCreateTime(new Date());
            experVideoMapper.insert(experVideo);
        }
        return new ResultUtil<Object>().setSuccessMsg("成功");
    }

    @PostMapping(value = "/delVideo")
    @ApiOperation(value = "删除", notes = "删除")
    public ReturnData<Object> delVideo(@RequestBody Student student) {
        QueryWrapper<ExperVideo> queryWrapper = new QueryWrapper<ExperVideo>();
        queryWrapper.eq("stu_id", student.getId());
        queryWrapper.eq("create_user", securityUtil.getCurrUser().getId());
        experVideoMapper.delete(queryWrapper);
        return new ResultUtil<Object>().setSuccessMsg("成功");
    }

    @PostMapping(value = "/getStudents")
    @ApiOperation(value = "获得学生列表", notes = "获得学生列表")
    public ReturnData<Object> getStudents(@RequestParam Map<String, String> searchVo) throws Exception {
        QueryWrapper<Student> queryWrapper = new QueryWrapper<Student>();
        //2、条件 ---------------- 根据专业id刷选条件
        if (StrUtil.isNotBlank(searchVo.get("orgId"))) {
            queryWrapper.eq("t.pro_id", searchVo.get("orgId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgYuanId"))) {
            queryWrapper.eq("t.org_yuan_id", searchVo.get("orgYuanId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgXiId"))) {
            queryWrapper.eq("t.org_xi_id", searchVo.get("orgXiId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("classId"))) {
            queryWrapper.eq("t.class_id", searchVo.get("classId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("termId"))) {
            queryWrapper.eq("t.team_id", searchVo.get("termId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("state"))) {
            queryWrapper.eq("t.state", searchVo.get("state"));
        }
        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("t.username", searchVo.get("name")).or().like("t.realname", searchVo.get("name")).or().like("t.sno", searchVo.get("name")).or().like("t.phone", searchVo.get("name"));
        }
        //3、发布时间
        if (StrUtil.isNotBlank(searchVo.get("startDate")) && StrUtil.isNotBlank(searchVo.get("endDate"))) {
            Date start = DateUtil.parse(searchVo.get("startDate"));
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.between("t.create_time", start, DateUtil.endOfDay(end));
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date start = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.gt("t.create_time", start);
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.lt("t.create_time", end);
        }

        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);

        //4、根据创建时间排序
        queryWrapper.orderByDesc("t.create_time");
        List<Student> students = studentMapper.findList(queryWrapper);
        return new ResultUtil<Object>().setData(students);
    }

    @ApiOperation(value = "导入学生信息")
    @PostMapping(value = "ImportStudent")
    public ReturnData ImportStudent(HttpServletRequest request, HttpServletResponse response, @RequestBody MultipartFile file, @RequestParam("orgYuanId") String orgYuanId, @RequestParam("orgXiId") String orgXiId, @RequestParam("orgId") String orgId, @RequestParam("classId") String classId) throws Exception {
        ReturnData returnData = new ReturnData();
        try {
            String f_name = file.getOriginalFilename();
            String[] suffix = f_name.split("\\.");
            ParseExcelUtil parseExcelUtil = new ParseExcelUtil();
            List<String[]> listString = new ArrayList<>();
            listString = parseExcelUtil.rosolveFile(file.getInputStream(), suffix[suffix.length - 1], 0);
            for (String[] item : listString) {
                if (item.length >= 7 && !item[0].equals("用户名") && StringUtils.isNotBlank(item[0].toString())) {
                    Student student = new Student();
                    student.setUsername(item[0]);
                    student.setPassword(new BCryptPasswordEncoder().encode("000000"));
                    student.setSex(item[1].equals("男") ? 1 : 2);
                    student.setSno(item[2]);
                    student.setRealname(item[3]);
                    student.setPhone(item[4]);
                    QueryWrapper<Term> queryWrapper = new QueryWrapper<Term>();
                    queryWrapper.eq("termname", item[5]);
                    queryWrapper.eq("state", 1);
                    List<Term> terms = iTermService.list(queryWrapper);
                    if (terms.size() > 0)
                        student.setTeamId(terms.get(0).getId());
                    student.setState(item[6].equals("开启") ? 1 : 0);
                    student.setOrgYuanId(orgYuanId);
                    student.setOrgXiId(orgXiId);
                    student.setProId(orgId);
                    student.setClassId(classId);
                    student.setCreateTime(new Date());
//                        if(securityUtil.getCurrUser()!=null){
//                            String currentUserId = securityUtil.getCurrUser().getId();
//                            student.setCreateUser(currentUserId);
//                        }
                    QueryWrapper<Student> studentQueryWrapper = new QueryWrapper<Student>();
                    studentQueryWrapper.eq("sno", item[2]);
                    List<Student> students = iStudentService.list(studentQueryWrapper);
                    if (students.size() > 0)
                        iStudentService.updateById(student);
                    else
                        iStudentService.save(student);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            return new ReturnData<Object>().error("出现异常，请联系系统管理员");
        }
        return new ReturnData().ok("导入成功！");

    }

    @Override
    public ReturnData<Student> getDetailById(String id) {
        return null;
    }


}
