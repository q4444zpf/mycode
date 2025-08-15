package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.*;
import com.hbsd._3dsy.st.service.IOptionService;
import com.hbsd._3dsy.st.service.ISubjectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 前端控制器  习题管理(题目表)
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/subject")
@Api(tags = {"题目管理"})
public class SubjectController implements BaseController<Subject> {

    @Autowired
    ISubjectService iSubjectService;

    @Autowired
    IOptionService iOptionService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部习题信息
     */
    @Override
    public ReturnData<IPage<Subject>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Subject> ipage = iSubjectService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<Subject>>().ok(ipage);
    }

    /*
    添加习题信息
     */
    @Override
    public ReturnData<Object> add(Subject entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        entity.getOption().forEach(o -> {
            o.setSubjectId(entity.getId());
            if (securityUtil.getCurrUser() != null) {
                String currentUserId = securityUtil.getCurrUser().getId();
                o.setCreateUser(currentUserId);
            }
            iOptionService.save(o);

        });
        //添加创建人
        if (securityUtil.getCurrUser() != null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iSubjectService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑习题信息
     */
    @Override
    public ReturnData<Object> edit(Subject entity, String accessToken) throws Exception {
        iSubjectService.updateById(entity);
        QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
        String id = entity.getId();
        queryWrapper.eq("subject_id", id);
        queryWrapper.eq("state", 1);
        iOptionService.remove(queryWrapper);
        entity.getOption().forEach(o -> {
            o.setSubjectId(entity.getId());
            if (securityUtil.getCurrUser() != null) {
                String currentUserId = securityUtil.getCurrUser().getId();
                o.setCreateUser(currentUserId);
            }
            iOptionService.save(o);

        });
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除习题
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for (String id : ids) {
            QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
            queryWrapper.eq("subject_id", id);
            queryWrapper.eq("state", 1);
            iOptionService.remove(queryWrapper);
            iSubjectService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取习题信息
     */
    @Override
    public ReturnData<Subject> getById(String id) {
        Subject entity = iSubjectService.getById(id);
        QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
        queryWrapper.eq("subject_id", entity.getId());
        List<Option> optionList = iOptionService.list(queryWrapper);
        entity.setOption(optionList);
        return new ReturnData<Subject>().ok(entity);
    }

    @PostMapping(value = "/getSubjectByid")
    @ApiOperation(value = "根据知识点获得习题列表", notes = "根据知识点获得习题列表")
    public ReturnData<Object> getSubjectByid(@RequestBody Subject subject) {
        QueryWrapper<Subject> subjectQueryWrapper = new QueryWrapper<Subject>();
        subjectQueryWrapper.eq("kp_id", subject.getKpId());
        subjectQueryWrapper.eq("deleted", 0);
        subjectQueryWrapper.orderByAsc("subject_name");
        List<Subject> subjects = iSubjectService.list(subjectQueryWrapper);
        subjects.forEach(o -> {
            QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
            queryWrapper.eq("subject_id", o.getId());
            queryWrapper.orderByAsc("option_no");
            List<Option> optionList = iOptionService.list(queryWrapper);
            o.setOption(optionList);
        });

        return new ReturnData<Object>().ok(subjects);
    }

    @PostMapping(value = "/getSubjecs")
    @ApiOperation(value = "获得习题列表", notes = "获得习题列表")
    public ReturnData<Object> getSubjects() {
        QueryWrapper<Subject> subjectQueryWrapper = new QueryWrapper<Subject>();
        subjectQueryWrapper.eq("deleted", 0);
        subjectQueryWrapper.eq("state", 1);
        List<Subject> subjects = iSubjectService.list(subjectQueryWrapper);
        subjects.forEach(o -> {
            QueryWrapper<Option> queryWrapper = new QueryWrapper<Option>();
            queryWrapper.eq("subject_id", o.getId());
            queryWrapper.orderByAsc("option_no");
            List<Option> optionList = iOptionService.list(queryWrapper);
            o.setOption(optionList);
        });

        return new ReturnData<Object>().ok(subjects);
    }


    @Override
    public ReturnData<Subject> getDetailById(String id) {
        return null;
    }
}
