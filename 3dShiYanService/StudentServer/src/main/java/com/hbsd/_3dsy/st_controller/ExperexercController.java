package com.hbsd._3dsy.st_controller;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;

import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.*;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.service.*;
import com.hbsd._3dsy.st.vo.*;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.service.mybatis.IUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.sf.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.spring.web.json.Json;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/experexerc")
@Api(tags = {"实验练习"})
public class ExperexercController implements BaseController<Experexerc> {
    @Autowired
    IExperexercService iExperexercService;
    @Autowired
    IExperimentService experimentService;
    @Autowired
    IUserService iUserService;
    @Autowired
    IClassService iClassService;


    @Autowired
    IExperexercChildService iExperexercChildService;
    @Autowired
    IStudentService iStudentService;
    @Autowired
    IExamininfoService iExamininfoService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部实验练习信息
     */
    @Override
    public ReturnData<IPage<Experexerc>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Experexerc> ipage = iExperexercService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<Experexerc>>().ok(ipage);

    }


    /*
    添加实验练习信息
     */
    @Override
    public ReturnData<Object> add(Experexerc entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if (securityUtil.getCurrUser() != null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        if (entity.getExperexercChildren() != null) {
            entity.getExperexercChildren().forEach(item -> {
                item.setExId(entity.getId());
                if (securityUtil.getCurrUser() != null) {
                    String currentUserId = securityUtil.getCurrUser().getId();
                    item.setCreateUser(currentUserId);
                }
                iExperexercChildService.save(item);

            });
        }
        //保存
        iExperexercService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");

    }


    /*
    编辑实验练习信息
     */
    @Override
    public ReturnData<Object> edit(Experexerc entity, String accessToken) throws Exception {
        iExperexercService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除实验类别信息
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for (String id : ids) {
            QueryWrapper<ExperexercChild> queryWrapper = new QueryWrapper<ExperexercChild>();
            queryWrapper.eq("ex_id", id);
            iExperexercChildService.remove(queryWrapper);

            iExperexercService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取实验类别信息
     */
    @Override
    public ReturnData<Experexerc> getById(String id) {
        Experexerc entity = iExperexercService.getById(id);
        QueryWrapper<ExperexercChild> queryWrapper = new QueryWrapper<ExperexercChild>();
        queryWrapper.eq("ex_id", id);
        entity.setExperexercChildren(iExperexercChildService.list(queryWrapper));
        return new ReturnData<Experexerc>().ok(entity);
    }

    @PostMapping(value = "/getexperexercs")
    @ApiOperation(value = "获得实验报告", notes = "获得实验报告")
    public ReturnData<Object> getexperexercs(@RequestParam String paramVo) {
        String ss = String.valueOf(JSON.parse(paramVo));
//        String ss=unicodeToChina(paramVo);
        IPage<Experexerc> ipage = null;
        ExparamVo paramVo1 = JSON.parseObject(ss, ExparamVo.class);
        if (paramVo1.getUserType().equals("1")) {

            Experiment experiment = experimentService.getById(paramVo1.getExamId());
            Map<String, String> searchVo = new HashMap<String, String>();
            searchVo.put("createUser", paramVo1.getUserId());
            searchVo.put("title", experiment.getExperName());
            searchVo.put("realname", paramVo1.getRealName());
            searchVo.put("sno", paramVo1.getSno());
            searchVo.put("className", paramVo1.getClassName());
            searchVo.put("startTime", paramVo1.getStartTime());
            searchVo.put("endTime", paramVo1.getEndTime());
            PageVo pageVo = new PageVo();
            pageVo.setPageNumber(paramVo1.getPageNumber());
            pageVo.setPageSize(paramVo1.getPageSize());
            pageVo.setOrder(paramVo1.getOrder());
            pageVo.setSort(paramVo1.getSort());
            ipage = iExperexercService.findPage(searchVo, PageUtil.initPage(pageVo), "2222");
            for (Experexerc item : ipage.getRecords()) {
                Student student = iStudentService.getById(item.getCreateUser());
                item.setRealname(student.getRealname());
                item.setSno(student.getSno());
                item.setSex(student.getSex());
                Class class1 = iClassService.getById(item.getClassId());
                item.setClassName(class1.getClassName());
                item.setRealname(student.getRealname());
                QueryWrapper<ExperexercChild> queryWrapper = new QueryWrapper<ExperexercChild>();
                queryWrapper.eq("ex_id", item.getId());
                item.setExperexercChildren(iExperexercChildService.list(queryWrapper));
            }
        } else {
            User user = iUserService.getById(paramVo1.getUserId());
            Experiment experiment = experimentService.getById(paramVo1.getExamId());
            Map<String, String> searchVo = new HashMap<String, String>();
            searchVo.put("classId", user.getClassId());
            searchVo.put("title", experiment.getExperName());
            searchVo.put("realname", paramVo1.getRealName());
            searchVo.put("sno", paramVo1.getSno());
            searchVo.put("className", paramVo1.getClassName());
            searchVo.put("startTime", paramVo1.getStartTime());
            searchVo.put("endTime", paramVo1.getEndTime());
            PageVo pageVo = new PageVo();
            pageVo.setPageNumber(paramVo1.getPageNumber());
            pageVo.setPageSize(paramVo1.getPageSize());
            pageVo.setOrder(paramVo1.getOrder());
            pageVo.setSort(paramVo1.getSort());
            ipage = iExperexercService.findPage(searchVo, PageUtil.initPage(pageVo), "2222");

            for (Experexerc item : ipage.getRecords()) {
                Student student = iStudentService.getById(item.getCreateUser());
                item.setSno(student.getSno());
                item.setRealname(student.getRealname());
                item.setSex(student.getSex());
                Class class1 = iClassService.getById(item.getClassId());
                item.setClassName(class1.getClassName());
                item.setRealname(student.getRealname());
                QueryWrapper<ExperexercChild> queryWrapper = new QueryWrapper<ExperexercChild>();
                queryWrapper.eq("ex_id", item.getId());
                item.setExperexercChildren(iExperexercChildService.list(queryWrapper));

            }
        }

        return new ReturnData<Object>().ok(ipage);
    }

    @Override
    public ReturnData<Experexerc> getDetailById(String id) {
        return null;
    }


    @PostMapping(value = "/saveExperexerc")
    @ApiOperation(value = "保存实验数据", notes = "保存实验数据")
    public ReturnData<Object> saveExperexerc(@RequestParam String saveVo) {

        String ss = String.valueOf(JSON.parse(saveVo));
        SaveVo info = JSON.parseObject(ss, SaveVo.class);
        Experexerc experexerc = new Experexerc();
        Student student = iStudentService.getById(info.getUserId());
        experexerc.setStuId(student.getId());
        Calendar calendar = Calendar.getInstance();
        experexerc.setStuYear(calendar.YEAR);
        experexerc.setClassId(student.getClassId());
        experexerc.setTermId(student.getTeamId());
        experexerc.setOrgId(student.getProId());
        experexerc.setOrgXiId(student.getOrgXiId());
        experexerc.setOrgYuanId(student.getOrgYuanId());
        experexerc.setCreateUser(student.getId());

        Experiment expInfo = experimentService.getById(info.getExamId());
        experexerc.setTitle(expInfo.getExperName());
        experexerc.setState(1);
//        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        String temptime = simpleDateFormat.format(saveVo.getTime());
        experexerc.setStartTime(new Date());
        experexerc.setAnswers(info.getAnswers());
        experexerc.setTimeUsed(info.getExamTime());
        experexerc.setAnsScore(Float.valueOf(info.getAnsScore()));
        experexerc.setRightAnswers(info.getRightAnswers());
        experexerc.setTiceDetail(info.getTiceDetail());
        experexerc.setTiceScore(info.getTiceScore());
        experexerc.setOptScore(info.getOptScore());
        experexerc.setCreateTime(new Date());
        ExperexercChild experexercChild = new ExperexercChild();
        experexercChild.setName("身高体重");
        experexercChild.setScore(info.getHeightAndWeight_score());
        experexercChild.setIntscore(Float.valueOf(info.getHeightAndWeight_intscore()));
        experexercChild.setNum(info.getHeightAndWeight_num());
        experexercChild.setProcess(Float.valueOf(info.getHeightAndWeight_Process()));
        experexercChild.setExId(experexerc.getId());
        experexercChild.setCreateTime(new Date());
        experexercChild.setCreateUser(experexerc.getCreateUser());
        iExperexercChildService.save(experexercChild);

        experexercChild = new ExperexercChild();
        experexercChild.setName("跳远");
        experexercChild.setScore(info.getJump_score());
        experexercChild.setIntscore(Float.valueOf(info.getJump_intscore()));
        experexercChild.setNum(info.getJump_num());
        experexercChild.setProcess(Float.valueOf(info.getJump_Process()));
        experexercChild.setExId(experexerc.getId());
        experexercChild.setCreateTime(new Date());
        experexercChild.setCreateUser(experexerc.getCreateUser());
        iExperexercChildService.save(experexercChild);

        experexercChild = new ExperexercChild();
        experexercChild.setName("肺活量");
        experexercChild.setScore(info.getVitalCapacity_score());
        experexercChild.setIntscore(Float.valueOf(info.getVitalCapacity_intscore()));
        experexercChild.setNum(info.getVitalCapacity_num());
        experexercChild.setProcess(Float.valueOf(info.getVitalCapacity_Process()));
        experexercChild.setExId(experexerc.getId());
        experexercChild.setCreateTime(new Date());
        experexercChild.setCreateUser(experexerc.getCreateUser());
        iExperexercChildService.save(experexercChild);

        experexercChild = new ExperexercChild();
        experexercChild.setName("引体向上");
        experexercChild.setScore(info.getPullUp_score());
        experexercChild.setIntscore(Float.valueOf(info.getPullUp_intscore()));
        experexercChild.setNum(info.getPullUp_num());
        experexercChild.setAddScore(Float.valueOf(info.getPullUp_addScore()));
        experexercChild.setProcess(Float.valueOf(info.getPullUp_Process()));
        experexercChild.setExId(experexerc.getId());
        experexercChild.setCreateTime(new Date());
        experexercChild.setCreateUser(experexerc.getCreateUser());
        iExperexercChildService.save(experexercChild);

        experexercChild = new ExperexercChild();
        experexercChild.setName("50米跑");
        experexercChild.setScore(info.getRun50M_score());
        experexercChild.setIntscore(Float.valueOf(info.getRun50M_intscore()));
        experexercChild.setNum(info.getRun50M_num());
        experexercChild.setProcess(Float.valueOf(info.getRun50M_Process()));
        experexercChild.setExId(experexerc.getId());
        experexercChild.setCreateTime(new Date());
        experexercChild.setCreateUser(experexerc.getCreateUser());
        iExperexercChildService.save(experexercChild);

        experexercChild = new ExperexercChild();
        experexercChild.setName("1000米跑");
        experexercChild.setScore(info.getRun1000M_score());
        experexercChild.setIntscore(Float.valueOf(info.getRun1000M_intscore()));
        experexercChild.setNum(info.getRun1000M_num());
        experexercChild.setProcess(Float.valueOf(info.getRun1000M_Process()));
        experexercChild.setAddScore(Float.valueOf(info.getRun1000M_addScore()));
        experexercChild.setExId(experexerc.getId());
        experexercChild.setCreateTime(new Date());
        experexercChild.setCreateUser(experexerc.getCreateUser());
        iExperexercChildService.save(experexercChild);

        experexercChild = new ExperexercChild();
        experexercChild.setName("坐位体前屈");
        experexercChild.setScore(info.getSitAndReach_score());
        experexercChild.setIntscore(Float.valueOf(info.getSitAndReach_intscore()));
        experexercChild.setNum(info.getSitAndReach_num());
        experexercChild.setProcess(Float.valueOf(info.getSitAndReach_Process()));
        experexercChild.setExId(experexerc.getId());
        experexercChild.setCreateTime(new Date());
        experexercChild.setCreateUser(experexerc.getCreateUser());
        iExperexercChildService.save(experexercChild);

        experexercChild = new ExperexercChild();
        experexercChild.setName("仰卧起坐");
        experexercChild.setScore(info.getSitUp_score());
        experexercChild.setIntscore(Float.valueOf(info.getSitUp_intscore()));
        experexercChild.setNum(info.getSitUp_num());
        experexercChild.setProcess(Float.valueOf(info.getSitUp_Process()));
        experexercChild.setAddScore(Float.valueOf(info.getSitUp_addScore()));
        experexercChild.setExId(experexerc.getId());
        experexercChild.setCreateTime(new Date());
        experexercChild.setCreateUser(experexerc.getCreateUser());
        iExperexercChildService.save(experexercChild);
        experexercChild = new ExperexercChild();

        experexercChild.setName("800米跑");
        experexercChild.setScore(info.getRun800M_score());
        experexercChild.setIntscore(Float.valueOf(info.getRun800M_intscore()));
        experexercChild.setNum(info.getRun800M_num());
        experexercChild.setProcess(Float.valueOf(info.getRun800M_Process()));
        experexercChild.setAddScore(Float.valueOf(info.getRun800M_addScore()));
        experexercChild.setExId(experexerc.getId());
        experexercChild.setCreateTime(new Date());
        experexercChild.setCreateUser(experexerc.getCreateUser());

        iExperexercChildService.save(experexercChild);
        iExperexercService.save(experexerc);
        return new ResultUtil<Object>().setSuccessMsg("保存成功");
    }


}
