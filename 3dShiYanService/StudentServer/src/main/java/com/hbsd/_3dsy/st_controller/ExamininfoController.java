package com.hbsd._3dsy.st_controller;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.*;
import com.hbsd._3dsy.st.service.*;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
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

    @Autowired
    ITestProcService iTestProcService;

    @Autowired
    IAnswerChildService iAnswerChildService;

    @Autowired
    IErrorSubjectService iErrorSubjectService;

    @Autowired
    ISubjectService iSubjectService;
    @Autowired
    IQuestionService iQuestionService;

    @Autowired
    IOptionService iOptionService;

    @Autowired
    SecurityUtil securityUtil;

    /*
        查询考试信息
         */
    @Override
    public ReturnData<IPage<Examininfo>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Examininfo> ipage = iExamininfoService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);

        return new ReturnData<IPage<Examininfo>>().ok(ipage);

    }

    /*
    添加考试信息
     */
    @Override
    public ReturnData<Object> add(Examininfo entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        QueryWrapper<Examininfo> examininfoQueryWrapper = new QueryWrapper<Examininfo>();
        examininfoQueryWrapper.eq("ge_id", entity.getGeId());
        examininfoQueryWrapper.eq("stu_id", entity.getStuId());
        iExamininfoService.remove(examininfoQueryWrapper);
        //添加创建人
        String userId = "";
        if (securityUtil.getCurrUser() != null) {
            userId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(userId);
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
                    item.setAnType(2);
                    if (securityUtil.getCurrUser() != null) {
                        String currentUserIdInner = securityUtil.getCurrUser().getId();
                        item.setCreateUser(currentUserIdInner);
                    }
                    iAnswerChildService.save(item);
                });
            }
        }

        // 添加错误库
        List<String> errorIds = Arrays.asList(entity.getErrorIdStr().split(","));
        List<String> errorAnswers = Arrays.asList(entity.getErrorAnswerStr().split(","));
        for (int i = 0; i < errorIds.size(); i++) {
            QueryWrapper<ErrorSubject> errorSubjectQueryWrapper=new QueryWrapper<ErrorSubject>();
            errorSubjectQueryWrapper.eq("question_id",errorIds.get(i));
            errorSubjectQueryWrapper.eq("create_user",entity.getStuId());
            iErrorSubjectService.remove(errorSubjectQueryWrapper);
            Question question=iQuestionService.getById(errorIds.get(i));
            Subject subject=iSubjectService.getById(question.getSubId());
            ErrorSubject errorSubject = new ErrorSubject();
            errorSubject.setCreateTime(new Date());
            errorSubject.setCreateUser(entity.getStuId());
            errorSubject.setQuestionId(errorIds.get(i));
            errorSubject.setRightAnswer(subject.getAnswer());
            errorSubject.setRemark(subject.getAnalysis());
           QueryWrapper<Option> optionQueryWrapper=new QueryWrapper<Option>();
           optionQueryWrapper.eq("subject_id",subject.getId());
            optionQueryWrapper.eq("deleted",0);
            optionQueryWrapper.orderByAsc("option_no");
           List<Option> options=iOptionService.list(optionQueryWrapper);
           String stroption="";
           for(Option option : options){
               stroption+=option.getOptionNo()+option.getOptionItem()+",";
            }
            stroption=stroption.substring(0,stroption.length()-1);
            // 0 没做 答案为空
            if ("0".equals(errorAnswers.get(i))) {
                errorSubject.setOptionAnswer(null);
            } else {
                errorSubject.setOptionAnswer(errorAnswers.get(i));
            }
            errorSubject.setOptionItem(stroption);
//            errorSubject.setCreateUser(userId);
            iErrorSubjectService.save(errorSubject);
        }

        //保存
        iExamininfoService.save(entity);

        return new ResultUtil<Object>().setData(entity);
    }

    /*
    编辑考试信息
     */
    @Override
    public ReturnData<Object> edit(Examininfo entity, String accessToken) throws Exception {
        iExamininfoService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除课程信息
     */
    @Override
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
            entity.setAnswerChildren(iAnswerChildService.list(queryWrapper));
        }
        return new ReturnData<Examininfo>().ok(entity);
    }


    @Override
    public ReturnData<Examininfo> getDetailById(String id) {
        return null;
    }

}
