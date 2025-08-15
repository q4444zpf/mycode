package com.hbsd._3dsy.st_controller;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.hbsd._3dsy.common.config.OnLineConfig;
import com.hbsd._3dsy.common.properties.MinioProperties;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.st.entity.*;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.mapper.ArticleMapper;
import com.hbsd._3dsy.st.mapper.TheoryMapper;
import com.hbsd._3dsy.st.service.*;
import com.hbsd._3dsy.st.vo.*;
import com.hbsd._3dsy.sys.entity.Updatesys;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.mapper.UpdatesysMapper;
import com.hbsd._3dsy.sys.service.mybatis.IUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
@Api(tags = {"实验对接接口"})
@RequestMapping("/st/api")
public class ApiController {
    @Autowired
    IExperexercService iExperexercService;
    @Autowired
    IExperimentService experimentService;
    @Autowired
    IClassService iClassService;
    @Autowired
    IStudentService iStudentService;
    @Autowired
    IUserService iUserService;
    @Resource
    OnLineConfig onLineConfig;
    @Autowired
    private MinioProperties minIo;

    @Autowired
    IExperexercChildService iExperexercChildService;

    @Resource
    TheoryMapper theoryMapper;
    @Resource
    UpdatesysMapper updatesysMapper;

    @Resource
    ArticleMapper articleMapper;
    @Autowired
    IExperexercChildStepService experexercChildStepService;
    @Autowired
    IExperexercChildAnswService  experexercChildAnswService;

    @Autowired
    ILabController iLabController;
    @Autowired
    IExperimentService iExperimentService;

    @Autowired
    IExperVideoService iExperVideoService;


    @Autowired
    SecurityUtil securityUtil;

    public String unicodeDecode(String string) {
        Pattern pattern = Pattern.compile("(\\\\u(\\p{XDigit}{4}))");
        Matcher matcher = pattern.matcher(string);
        char ch;
        while (matcher.find()) {
            ch = (char) Integer.parseInt(matcher.group(2), 16);
            string = string.replace(matcher.group(1), ch + "");
        }
        return string;

    }
    @PostMapping(value = "/login")
    @ApiOperation(value = "登录", notes = "登录")
    public JSONObject login(@RequestParam String paramVo) {
        JSONObject jsonObject=new JSONObject();
        paramVo=unicodeDecode(paramVo);
        String ss = String.valueOf(JSON.parse(paramVo));
        LoginVo loginVo=JSON.parseObject(ss, LoginVo.class);
        QueryWrapper<Student> studentQueryWrapper=new  QueryWrapper<Student>();
        studentQueryWrapper.eq("username",loginVo.getAccount());
//        studentQueryWrapper.eq("state",1);
        List<Student> list=iStudentService.list(studentQueryWrapper);
        if(list.size()>0){
            Student one=list.get(0);
            if(one.getState()==1) {
                if (new BCryptPasswordEncoder().matches(loginVo.getPassword(), one.getPassword())) {
                    jsonObject.put("studentId", one.getId());
                    jsonObject.put("username", one.getUsername());
                    jsonObject.put("realname", one.getRealname());
                    jsonObject.put("duration1", one.getDuration1());
                    jsonObject.put("duration2", one.getDuration2());
                    jsonObject.put("duration3", one.getDuration3());
                    jsonObject.put("duration4", one.getDuration4());
                    jsonObject.put("score1", one.getScore1());
                    jsonObject.put("score2", one.getScore2());
                    jsonObject.put("score3", one.getScore3());
                    jsonObject.put("score4", one.getScore4());
                    jsonObject.put("result", true);
                    jsonObject.put("sum", one.getDuration1() + one.getDuration2() + one.getDuration3() + one.getDuration4());
                    jsonObject.put("msg", "");
                } else {
                    jsonObject.put("result", false);
                    jsonObject.put("msg", "密码不正确");
                }
            }else{
                jsonObject.put("result", false);
                jsonObject.put("msg", "关服中");
            }
        }else{

                jsonObject.put("result", false);
                jsonObject.put("msg", "用户不存在");
          }
        return jsonObject;
    }
    @PostMapping(value = "/getFileList")
    @ApiOperation(value = "获得科普文件列表", notes = "获得科普文件列表")
    public JSONObject getFileList() throws ParseException {
        JSONObject jsonObject = new JSONObject();
        QueryWrapper<Theory> theoryQueryWrapper = new QueryWrapper<Theory>();
        theoryQueryWrapper.eq("state", 1);
        theoryQueryWrapper.eq("deleted", 0);
        List<Theory> theories = theoryMapper.selectList(theoryQueryWrapper);
        JSONArray jsonArray = new JSONArray();
        for (Theory temp : theories) {
            JSONObject tmp = new JSONObject();
            tmp.put("FileName", temp.getThName());
            tmp.put("AnnexName", temp.getFileUrl().substring(temp.getFileUrl().lastIndexOf("/") + 1));
            String filetype = "";
            switch (temp.getFileType()) {
                case 1:
                    filetype = "图文";
                    break;
                case 2:
                    filetype = "视频";
                    break;
                default:
                    filetype = "json";
                    break;
            }
            tmp.put("fileType", filetype);
            tmp.put("fileUrl",minIo.getUrl()+ temp.getFileUrl());
            jsonArray.add(tmp);
        }
        jsonObject.put("result", true);
        jsonObject.put("list", jsonArray);
        jsonObject.put("msg", "");
        return jsonObject;
    }
    @PostMapping(value = "/getContentList")
    @ApiOperation(value = "获得科普内容列表", notes = "获得科普文件列表")
    public JSONObject getContentList() throws ParseException {
        JSONObject jsonObject = new JSONObject();
        QueryWrapper<Article> articleQueryWrapper = new QueryWrapper<Article>();
        articleQueryWrapper.eq("state", 1);
        articleQueryWrapper.eq("deleted", 0);
        List<Article> theories = articleMapper.selectList(articleQueryWrapper);
        JSONArray jsonArray = new JSONArray();
        for (Article temp : theories) {
            JSONObject tmp = new JSONObject();
            tmp.put("title", temp.getArTitle());
            tmp.put("centen", temp.getArCenten());
            jsonArray.add(tmp);
        }
        jsonObject.put("result", true);
        jsonObject.put("list", jsonArray);
        jsonObject.put("msg", "");
        return jsonObject;
    }
    @PostMapping(value = "/start")
    @ApiOperation(value = "实验开始", notes = "实验开始")
    public JSONObject start(@RequestParam String paramVo) throws ParseException {
        JSONObject jsonObject = new JSONObject();
        paramVo=unicodeDecode(paramVo);
        String ss = String.valueOf(JSON.parse(paramVo));
        ExperMVo experMVo = JSON.parseObject(ss, ExperMVo.class);
        QueryWrapper<Student> studentQueryWrapper = new QueryWrapper<Student>();
        studentQueryWrapper.eq("username", experMVo.getAccount());
        studentQueryWrapper.eq("state", 1);
        List<Student> list = iStudentService.list(studentQueryWrapper);
        if (list.size() > 0) {
            Student one = list.get(0);
            Experexerc experexerc = new Experexerc();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            experexerc.setStartTime(simpleDateFormat.parse(experMVo.getStartTime()));
            QueryWrapper<Experiment> experimentQueryWrapper=new QueryWrapper<>();
            experimentQueryWrapper.eq("exper_name",experMVo.getTitle());
            List<Experiment> experiments = experimentService.list(experimentQueryWrapper);
            if(experiments.size()>0) {
                Experiment experiment=experiments.get(0);
                experexerc.setExpId(experiment.getId());
                experexerc.setTitle(experiment.getExperName());
//            experexerc.setModule(experMVo.getModule());
                experexerc.setCreateUser(one.getId());
                experexerc.setStuId(one.getId());
                experexerc.setCreateTime(new Date());
                experexerc.setState(1);
                experexerc.setOriginId(one.getProId());
                experexerc.setOrgXiId(one.getOrgXiId());
                experexerc.setOrgYuanId(one.getOrgYuanId());
                experexerc.setTermId(one.getTeamId());
                experexerc.setClassId(one.getClassId());
                experexerc.setOriginId(one.getProId());
                iExperexercService.save(experexerc);
                one.setIsLogin(1);
                one.setLoginTime(new Date());
                one.setVedioUrl(onLineConfig.getFvodieurl());
                one.setExperName(experiment.getExperName());
                iStudentService.updateById(one);
                jsonObject.put("result", true);
                jsonObject.put("studentId",one.getId());
                jsonObject.put("vedioUrl",onLineConfig.getVodieurl());
                jsonObject.put("expId", experexerc.getId());
                jsonObject.put("msg", "");
            }else{
                jsonObject.put("result", false);
                jsonObject.put("msg", "实验不存在");
            }

        } else {
            jsonObject.put("result", false);
            jsonObject.put("msg", "用户不存在");
        }
        return jsonObject;
    }



    @PostMapping(value = "/updatStep")
    @ApiOperation(value = "上传步骤", notes = "上传步骤")
    public JSONObject updatStep(@RequestParam String paramVo) throws ParseException {
        JSONObject jsonObject = new JSONObject();
        paramVo=unicodeDecode(paramVo);
        String ss = String.valueOf(JSON.parse(paramVo));
        StepVo stepVo = JSON.parseObject(ss, StepVo.class);
        QueryWrapper<Experexerc> experexercQueryWrapper = new QueryWrapper<Experexerc>();
        experexercQueryWrapper.eq("id", stepVo.getExpId());
        experexercQueryWrapper.eq("state", 1);
        List<Experexerc> list = iExperexercService.list(experexercQueryWrapper);
        if (list.size() > 0) {
            Experexerc ex = list.get(0);
            ExperexercChildStep experexercChildStep = new ExperexercChildStep();
            experexercChildStep.setCreateUser(ex.getCreateUser());
            experexercChildStep.setExId(stepVo.getExpId());
            experexercChildStep.setStep(stepVo.getStep());
//            experexercChildStep.setModule(stepVo.getModule());
           if(Double.valueOf(stepVo.getScore())==Double.valueOf(stepVo.getMaxScore()))
            experexercChildStep.setIsRight(true);
            else experexercChildStep.setIsRight(false);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date startTime = simpleDateFormat.parse(stepVo.getStartTime());
            Date endTime = simpleDateFormat.parse(stepVo.getEndTime());
            experexercChildStep.setScoringModel(stepVo.getScoringModel());
            experexercChildStep.setRepeatCount(1);
            experexercChildStep.setScore(Double.valueOf(stepVo.getScore()));
            experexercChildStep.setMaxScore(Double.valueOf(stepVo.getMaxScore()));
            experexercChildStep.setStartTime(startTime);
            experexercChildStep.setEndTime(endTime);
            experexercChildStep.setCreateTime(new Date());
            experexercChildStep.setState(1);
            experexercChildStep.setTitle(stepVo.getModule());
            experexercChildStep.setTimeUsed(Integer.parseInt(stepVo.getTimeUsed()));
            experexercChildStep.setExpectTime(Integer.parseInt(stepVo.getTimeUsed()));
            experexercChildStep.setIsRight(stepVo.getIsRight());
            experexercChildStepService.save(experexercChildStep);
            jsonObject.put("result", true);
            jsonObject.put("msg", "");

        } else {
            jsonObject.put("result", false);
            jsonObject.put("msg", "实验模块未练习");
        }
        return jsonObject;
    }

    @PostMapping(value = "/end")
    @ApiOperation(value = "实验结束", notes = "实验结束")
    public JSONObject end(@RequestParam String paramVo) throws Exception {
        JSONObject jsonObject = new JSONObject();
        paramVo=unicodeDecode(paramVo);
        String ss = String.valueOf(JSON.parse(paramVo));
        ExparExercVo experMVo = JSON.parseObject(ss, ExparExercVo.class);
        QueryWrapper<Experexerc> experexercQueryWrapper = new QueryWrapper<Experexerc>();
        experexercQueryWrapper.eq("id", experMVo.getExpId());
        experexercQueryWrapper.eq("state", 1);
        List<Experexerc> list = iExperexercService.list(experexercQueryWrapper);
        List<StepInfo> steps = new ArrayList<>();
        if (list.size() > 0) {
            Experexerc ex = list.get(0);
            List<ExperexercChildStep> childStepList = experexercChildStepService.list(new QueryWrapper<ExperexercChildStep>().eq("ex_id", ex.getId()));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            ex.setEndTime(simpleDateFormat.parse(experMVo.getEndTime()));
            ex.setScore(Double.valueOf(experMVo.getScore()));
            long second = DateUtil.between(ex.getEndTime(), ex.getStartTime(), DateUnit.SECOND);
            ex.setTimeUsed((int) second);
            iExperexercService.updateById(ex);

            Student student = iStudentService.getById(ex.getCreateUser());
            student.setIsLogin(0);
            student.setVedioState(0);
            float tmp=Float.valueOf(experMVo.getScore());
            switch (student.getExperName()) {
                case "VR甲肝流调":
                    if (student.getScore1() < tmp) {
                        student.setScore1(tmp);
                    }
                    student.setDuration1(student.getDuration1() + ex.getTimeUsed());
                    break;
                case "VR食物中毒":
                    if (student.getScore2() < tmp) {
                        student.setScore2(tmp);
                    }
                    student.setDuration2(student.getDuration2() + ex.getTimeUsed());
                    break;
                case "VR洪涝灾害流调":
                    if (student.getScore3() < tmp) {
                        student.setScore3(tmp);
                    }
//                    student.setScore3(tmp);
                    student.setDuration3(student.getDuration3() + ex.getTimeUsed());
                    break;
                case "VR鼠疫疫情流调":
                    if (student.getScore4() < tmp) {
                        student.setScore4(tmp);
                    }
//                    student.setScore4(tmp);
                    student.setDuration4(student.getDuration4() + ex.getTimeUsed());
                    break;
            }
            student.setVedioUrl("");
            iStudentService.updateById(student);
                jsonObject.put("result", true);
                jsonObject.put("msg", "");


        } else {
            jsonObject.put("result", false);
            jsonObject.put("msg", "练习不存在");
        }
        return jsonObject;
    }
    @PostMapping(value = "/updatQuestion")
    @ApiOperation(value = "上传选择题", notes = "上传选择题")
    public JSONObject updatQuestion(@RequestParam String paramVo) throws ParseException {
        JSONObject jsonObject=new JSONObject();
        paramVo=unicodeDecode(paramVo);
        String ss = String.valueOf(JSON.parse(paramVo));
        SubjectVo subjectVo=JSON.parseObject(ss, SubjectVo.class);
        QueryWrapper<Experexerc> experexercQueryWrapper=new  QueryWrapper<Experexerc>();
        experexercQueryWrapper.eq("id",subjectVo.getExpId());
        experexercQueryWrapper.eq("state",1);
        List<Experexerc> list=iExperexercService.list(experexercQueryWrapper);
        if(list.size()>0){
            Experexerc ex=list.get(0);
            ExperexercChildAnsw experexercChildAnsw=new ExperexercChildAnsw();
            experexercChildAnsw.setCreateUser(ex.getCreateUser());
            experexercChildAnsw.setExId(subjectVo.getExpId());
            experexercChildAnsw.setTitle(subjectVo.getTitle());
            experexercChildAnsw.setOptions(String.join(",",subjectVo.getOptions()));
            if(subjectVo.getIsRight().equals("true"))
                experexercChildAnsw.setIsRight(true);
            else experexercChildAnsw.setIsRight(false);
            experexercChildAnsw.setState(1);
            experexercChildAnsw.setCreateTime(new Date());
            experexercChildAnsw.setScore(subjectVo.getScore());
            experexercChildAnsw.setQuestAns(subjectVo.getQuestAns());
            experexercChildAnsw.setUserAnswer(String.join(",",subjectVo.getUserAnswer()));
            experexercChildAnswService.save(experexercChildAnsw);
            jsonObject.put("result",true);
            jsonObject.put("msg","");

        }else{
            jsonObject.put("result",false);
            jsonObject.put("msg","实验模块未练习");
        }
        return jsonObject;
    }
    @PostMapping(value = "/getVideoState")
    @ApiOperation(value = "获得观摩状态", notes = "获得观摩状态")
    public JSONObject getVideo(@RequestParam String paramVo) {
        JSONObject jsonObject=new JSONObject();
        String ss = String.valueOf(JSON.parse(paramVo));
        VodieParam loginVo=JSON.parseObject(ss, VodieParam.class);
        Student student=iStudentService.getById(loginVo.getStudentId());
        if(student!=null) {
            iStudentService.updateById(student);
            jsonObject.put("state",student.getVedioState());
            jsonObject.put("result", true);
            jsonObject.put("msg", "");
            return jsonObject;
        }else{
            jsonObject.put("result", false);
            jsonObject.put("msg", "用户不存在");
            return jsonObject;
        }
    }
    @PostMapping(value = "/getCloseState")
    @ApiOperation(value = "关服", notes = "关服")
    public JSONObject getUpdateState(@RequestParam String paramVo) {

        QueryWrapper<Student> studentQueryWrapper=new  QueryWrapper<Student>();
        List<Student> students=iStudentService.list(studentQueryWrapper);
        for(Student student:students){
            student.setState(0);
            iStudentService.updateById(student);
        }

        QueryWrapper<User> userQueryWrapper=new  QueryWrapper<User>();
        List<User> users=iUserService.list(userQueryWrapper);
        for(User user:users){
            user.setState(0);
            iUserService.updateById(user);
        }
        JSONObject jsonObject=new JSONObject();
        jsonObject.put("result", true);
        jsonObject.put("msg", "关服成功");
        return  jsonObject;
    }
    @PostMapping(value = "/getOpenState")
    @ApiOperation(value = "开服", notes = "开服")
    public JSONObject getOpenState(@RequestParam String paramVo) {

        QueryWrapper<Student> studentQueryWrapper=new  QueryWrapper<Student>();
        List<Student> students=iStudentService.list(studentQueryWrapper);
        for(Student student:students){
            student.setState(1);
            iStudentService.updateById(student);
        }

        QueryWrapper<User> userQueryWrapper=new  QueryWrapper<User>();
        List<User> users=iUserService.list(userQueryWrapper);
        for(User user:users){
            user.setState(1);
            iUserService.updateById(user);
        }
        JSONObject jsonObject=new JSONObject();
        jsonObject.put("result", true);
        jsonObject.put("msg", "开服成功");
        return  jsonObject;
    }

}
