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
import com.hbsd._3dsy.st.service.IOptionService;
import com.hbsd._3dsy.st.service.IQuestionService;
import com.hbsd._3dsy.st.service.ISubjectService;
import com.hbsd._3dsy.st.service.ITestPageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * <p>
 * 前端控制器  试卷信息管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/server/testPage")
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
    @LogRecord(name = "试卷信息管理--查看分页", type = "")
    public ReturnData<IPage<TestPage>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<TestPage> ipage = iTestPageService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<TestPage>>().ok(ipage);
    }

    /*
    添加试卷信息
     */
    @Override
    @LogRecord(name = "试卷信息管理--添加", type = "")
    public ReturnData<Object> add(TestPage entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if (securityUtil.getCurrUser() != null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        entity.getQuestions().forEach(o -> {
            o.setTestId(entity.getId());
            if (securityUtil.getCurrUser() != null) {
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
    @LogRecord(name = "试卷信息管理--修改", type = "")
    public ReturnData<Object> edit(TestPage entity, String accessToken) throws Exception {
        iTestPageService.updateById(entity);
        iQuestionService.removeByTestId(entity.getId());
        entity.getQuestions().forEach(o -> {
            o.setId("");
            o.setId(o.getId());
            o.setTestId(entity.getId());
            if (securityUtil.getCurrUser() != null) {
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
    @LogRecord(name = "试卷信息管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for (String id : ids) {
            QueryWrapper<Question> queryWrapper = new QueryWrapper<Question>();
            queryWrapper.eq("test_id", id);
            queryWrapper.eq("state", 1);
            iQuestionService.remove(queryWrapper);
            iTestPageService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过多个id，批量删除学生信息
     */
    @LogRecord(name = "试卷信息--批量删除", type = "")
    @GetMapping(value = "/delTestpageAll")
    @ApiOperation(value = "批量删除", notes = "批量删除")
    public ReturnData<Object> delTestpageAll(@RequestParam Map<String, String> searchVo) {
        String ids = searchVo.get("ids");
        List<String> idsArr = new ArrayList<>();
        if (ids != null) {
            idsArr = Arrays.asList(ids.split(","));
        }
        for (String id : idsArr) {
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
        QueryWrapper<Question> queryWrapper = new QueryWrapper<Question>();
        queryWrapper.eq("q.test_id", entity.getId());
        queryWrapper.eq("q.deleted", 0);
        queryWrapper.orderByAsc("q.qindex");
        List<Question> optionList = iQuestionService.findOption(queryWrapper);
        entity.setQuestions(optionList);
        return new ReturnData<TestPage>().ok(entity);
    }

    @GetMapping(value = "/getQuestions/{id}")
    @ApiOperation(value = "根据试卷id获得题目列表", notes = "根据试卷id获得题目列表")
    public ReturnData<Object> getzhuanyes(@PathVariable String id) {
        QueryWrapper<Question> queryWrapper = new QueryWrapper<Question>();
        queryWrapper.eq("q.test_id", id);
        queryWrapper.eq("q.deleted", 0);
        queryWrapper.orderByAsc("q.qindex");
        List<Question> entity = iQuestionService.findOption(queryWrapper);
        return new ReturnData<Object>().ok(entity);
    }

    @PostMapping(value = "/getTests")
    @ApiOperation(value = "根据试卷列表", notes = "根据试卷列表")
    public ReturnData<Object> getTests() {
        List<TestPage> entity = iTestPageService.list();
        return new ReturnData<Object>().ok(entity);
    }


    @Override
    public ReturnData<TestPage> getDetailById(String id) {
        return null;
    }
}
