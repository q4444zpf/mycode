package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Option;
import com.hbsd._3dsy.st.entity.Question;
import com.hbsd._3dsy.st.entity.Subject;
import com.hbsd._3dsy.st.entity.TestPage;
import com.hbsd._3dsy.st.service.IOptionService;
import com.hbsd._3dsy.st.service.IQuestionService;
import com.hbsd._3dsy.st.service.ISubjectService;
import com.hbsd._3dsy.st.service.ITestPageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器  试卷信息管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/test-page")
@Api(tags = {"试卷信息"})
public class TestPageController implements BaseController<TestPage> {

    @Autowired
    ITestPageService iTestPageService;
    @Autowired
    ISubjectService iSubjectService;
    @Autowired
    IOptionService iOptionService;
    @Autowired
    IQuestionService iQuestionService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部试卷信息
     */
    @Override
    public ReturnData<IPage<TestPage>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<TestPage> ipage = iTestPageService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return null;
    }

    /*
    添加试卷信息
     */
    @Override
    public ReturnData<Object> add(TestPage entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        entity.getQuestions().forEach(o->{
            o.setTestId(entity.getId());
            if(securityUtil.getCurrUser()!=null){
                String currentUserId = securityUtil.getCurrUser().getId();
                o.setCreateUser(currentUserId);
            }
            iQuestionService.save(o);

        });
         //保存
        iTestPageService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑试卷信息
     */
    @Override
    public ReturnData<Object> edit(TestPage entity, String accessToken) throws Exception {
        iTestPageService.updateById(entity);
        QueryWrapper<Question> queryWrapper = new QueryWrapper<Question>();
        String id=entity.getId();
        queryWrapper.eq("test_id",id);
        queryWrapper.eq("state", 1);
        iQuestionService.remove(queryWrapper);
         entity.getQuestions().forEach(o->{
            o.setTestId(entity.getId());
            if(securityUtil.getCurrUser()!=null){
                String currentUserId = securityUtil.getCurrUser().getId();
                o.setCreateUser(currentUserId);
            }
            iQuestionService.save(o);

        });
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除试卷信息
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            QueryWrapper<Question> queryWrapper = new QueryWrapper<Question>();
           queryWrapper.eq("test_id",id);
            queryWrapper.eq("state", 1);
            iQuestionService.remove(queryWrapper);
            iTestPageService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取试卷信息
     */
    @Override
    public ReturnData<TestPage> getById(String id) {
        TestPage entity = iTestPageService.getById(id);
        return new ReturnData<TestPage>().ok(entity);
    }
    @GetMapping(value = "/getQuestions/{id}")
    @ApiOperation(value = "根据试卷id获得题目列表", notes = "根据试卷id获得题目列表")
    public ReturnData<Object> getzhuanyes(@PathVariable String id) {
        QueryWrapper<Question> queryWrapper = new QueryWrapper<Question>();
        queryWrapper.eq("test_id", id);
        queryWrapper.eq("state", 1);
        queryWrapper.orderByAsc("qindex");
        List<Question> entity = iQuestionService.list(queryWrapper);
        entity.forEach(o->{
            Subject subject=iSubjectService.getById(o.getSubId());
            QueryWrapper<Option> questionQueryWrapper = new QueryWrapper<Option>();
            questionQueryWrapper.eq("subject_id", subject.getId());
            questionQueryWrapper.eq("state", 1);
            questionQueryWrapper.orderByAsc("option_no");
            subject.setOption( iOptionService.list(questionQueryWrapper));
            o.setSubject(subject);
        });
        return new ReturnData<Object>().ok(entity);
    }


    @Override
    public ReturnData<TestPage> getDetailById(String id) {
        return null;
    }
}
