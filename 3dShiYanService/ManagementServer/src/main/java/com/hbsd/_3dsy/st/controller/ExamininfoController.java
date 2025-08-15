package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.*;
import com.hbsd._3dsy.st.mapper.ExamininfoMapper;
import com.hbsd._3dsy.st.mapper.ExperVideoMapper;
import com.hbsd._3dsy.st.service.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/examininfo")
@Api(tags = {"考试信息表"})
public class ExamininfoController implements BaseController<Examininfo> {

    @Autowired
    IExamininfoService iExamininfoService;
    @Resource
    ExamininfoMapper examininfoMapper;

    @Autowired
    ITestProcService iTestProcService;

    @Autowired
    IAnswerChildService iAnswerChildService;

    @Autowired
    ISubjectService iSubjectService;

    @Autowired
    SecurityUtil securityUtil;

    // 查询考试信息
    @Override
    @LogRecord(name = "考试信息--查看分页", type = "")
    public ReturnData<IPage<Examininfo>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Examininfo> ipage = iExamininfoService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<Examininfo>>().ok(ipage);
    }
    @GetMapping(value = "/FenXin")
    @ApiOperation(value = "成绩分析--查看分页", notes = "成绩分析--查看分页")
    @LogRecord(name = "成绩分析--查看分页", type = "")
    public ReturnData<IPage<Examininfo>> FenXin(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        IPage<Examininfo> ipage = iExamininfoService.FenXin(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<Examininfo>>().ok(ipage);
    }

    @GetMapping(value = "/manCount")
    @ApiOperation(value = "成绩等级分步人数", notes = "成绩等级分步人数")
    @LogRecord(name = "成绩等级分步人数", type = "")
    public ReturnData<Examininfo> manCount(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
       Examininfo examininfo= examininfoMapper.manCount();
        return new ReturnData<Examininfo>().ok(examininfo);
    }

    @GetMapping(value = "/AchievementAnx")
    @ApiOperation(value = "成绩分析", notes = "成绩分析")
    @LogRecord(name = "成绩分析", type = "")
    public ReturnData<Examininfo> AchievementAnx(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        Examininfo examininfo= examininfoMapper.AchievementAnx();
        return new ReturnData<Examininfo>().ok(examininfo);
    }

    @GetMapping(value = "/avgYear")
    @ApiOperation(value = "每场平均分数", notes = "每场平均分数")
    @LogRecord(name = "每场平均分数", type = "")
    public ReturnData<List<Examininfo>> avgYear(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        List<Examininfo> examininfo= examininfoMapper.avgYear();
        return new ReturnData<List<Examininfo>>().ok(examininfo);
    }
    /*
    添加考试信息
     */
    @Override
    @LogRecord(name = "考试信息--添加", type = "")
    public ReturnData<Object> add(Examininfo entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if (securityUtil.getCurrUser() != null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        if (entity.getTestType() == 2) {
            if (entity.getTestProcs() != null) {
                entity.getTestProcs().forEach(item -> {
                    item.setExId(entity.getId());
                    if (securityUtil.getCurrUser() != null) {
                        String currentUserId = securityUtil.getCurrUser().getId();
                        item.setCreateUser(currentUserId);
                    }
                    iTestProcService.save(item);

                });
            }
        } else {
            if (entity.getAnswerChildren() != null) {
                entity.getAnswerChildren().forEach(item -> {
                    item.setAnId(entity.getId());
                    item.setAnType(1);
                    Subject subject = iSubjectService.getById(item.getSubjectId());
                    item.setSubjectName(subject.getSubjectContent());
                    if (securityUtil.getCurrUser() != null) {
                        String currentUserId = securityUtil.getCurrUser().getId();
                        item.setCreateUser(currentUserId);
                    }
                    iAnswerChildService.save(item);

                });
            }
        }

        //保存
        iExamininfoService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑考试信息
     */
    @Override
    @LogRecord(name = "考试信息--修改", type = "")
    public ReturnData<Object> edit(Examininfo entity, String accessToken) throws Exception {
        iExamininfoService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除课程信息
     */
    @Override
    @LogRecord(name = "考试信息--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for (String id : ids) {
            Examininfo examininfo = iExamininfoService.getById(id);
            if (examininfo.getTestType() == 2) {
                QueryWrapper<TestProc> queryWrapper = new QueryWrapper<TestProc>();
                queryWrapper.eq("ex_id", id);
                iTestProcService.remove(queryWrapper);
            } else {
                QueryWrapper<AnswerChild> queryWrapper = new QueryWrapper<AnswerChild>();
                queryWrapper.eq("an_id", id);
                List<AnswerChild> answers = iAnswerChildService.list(queryWrapper);
                for (AnswerChild item : answers) {
                    iAnswerChildService.removeById(item.getId());
                }
            }
            iExamininfoService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id获取课程信息
     */
    @Override
    public ReturnData<Examininfo> getById(String id) {
        Examininfo entity = iExamininfoService.getById(id);
        if (entity.getTestType() == 2) {
            QueryWrapper<TestProc> queryWrapper = new QueryWrapper<TestProc>();
            queryWrapper.eq("ex_id", id);
            entity.setTestProcs(iTestProcService.list(queryWrapper));
        } else {
            QueryWrapper<AnswerChild> queryWrapper = new QueryWrapper<AnswerChild>();
            queryWrapper.eq("an_id", id);
            queryWrapper.eq("deleted", 0);
            queryWrapper.orderByAsc("subject_no");
            entity.setAnswerChildren(iAnswerChildService.list(queryWrapper));
        }
        return new ReturnData<Examininfo>().ok(entity);
    }


    @Override
    public ReturnData<Examininfo> getDetailById(String id) {
        return null;
    }


//    @GetMapping("/getAnalysis")
//    @ApiOperation("获取成绩分析")
//    public ReturnData<Map<String, String>> getAnalysis() {
//        Map<String, String> analysisMap = iExamininfoService.getAnalysis();
//        return new ReturnData<Map<String, String>>().ok(analysisMap);
//    }

}
