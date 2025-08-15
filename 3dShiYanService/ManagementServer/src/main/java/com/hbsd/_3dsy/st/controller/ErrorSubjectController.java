package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.ErrorSubject;
import com.hbsd._3dsy.st.entity.Option;
import com.hbsd._3dsy.st.service.IErrorSubjectService;
import com.hbsd._3dsy.st.service.IOptionService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 前端控制器  习题练习(学生答题表)
 * </p>
 *
 * @author jddkz
 * @since 2024-04-02
 */
@RestController
@RequestMapping("/st/errorSubject")
@Api(tags = {"错误回顾"})
public class ErrorSubjectController implements BaseController<ErrorSubject> {

    @Autowired
    IErrorSubjectService iErrorSubjectService;

    @Autowired
    IOptionService iOptionService;

    @Override
    public ReturnData<IPage<ErrorSubject>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<ErrorSubject> ipage = iErrorSubjectService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<ErrorSubject>>().ok(ipage);
    }

    @Override
    public ReturnData<Object> add(ErrorSubject entity, String accessToken) {
        return null;
    }

    @Override
    public ReturnData<Object> edit(ErrorSubject entity, String accessToken) throws Exception {
        return null;
    }

    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        return null;
    }

    @Override
    public ReturnData<ErrorSubject> getById(String id) {
        ErrorSubject errorSubject = iErrorSubjectService.getById(id);
        QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
        queryWrapper.eq("subject_id", errorSubject.getSubId());
        queryWrapper.orderByAsc("option_no");
        List<Option> optionList = iOptionService.list(queryWrapper);
        errorSubject.setOptions(optionList);

        try {
            // 单选
            if (errorSubject.getSubType() == 1) {
                if (errorSubject.getOptionAnswer() == null) {
                    errorSubject.setOptionAnswerShow("");
                } else {
                    errorSubject.setOptionAnswerShow(errorSubject.getOptionAnswer());
                }
            } else if (errorSubject.getSubType() == 2) {// 多选
                if (errorSubject.getOptionAnswer() == null) {
                    errorSubject.setOptionAnswerShow(new ArrayList<>());
                } else {
                    List<String> answers = Arrays.asList(errorSubject.getOptionAnswer().split(""));
                    errorSubject.setOptionAnswerShow(answers);
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return new ReturnData<ErrorSubject>().ok(errorSubject);
    }

    @Override
    public ReturnData<ErrorSubject> getDetailById(String id) {
        return null;
    }

}
