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
import com.hbsd._3dsy.st.entity.Notice;
import com.hbsd._3dsy.st.entity.Organization;
import com.hbsd._3dsy.st.service.ICurriculumService;
import com.hbsd._3dsy.st.service.IOrganizationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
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
 * 前端控制器
 * </p>
 *
 * @author jddkz
 * @since 2024-03-27
 */
@RestController
@Api(tags = {"单位管理"})
@RequestMapping("/st/organization")
public class OrganizationController implements BaseController<Organization> {

    @Autowired
    IOrganizationService iOrganizationService;

    @Autowired
    SecurityUtil securityUtil;

    /*
   查询全部通知公告信息
    */
    @Override
    @LogRecord(name = "组织机构--查看分页", type = "")
    public ReturnData<IPage<Organization>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Organization> ipage = iOrganizationService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<Organization>>().ok(ipage);
    }

    /*
    添加通知公告信息
     */
    @Override
    @LogRecord(name = "单位管理--添加", type = "")
    public ReturnData<Object> add(Organization entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if (securityUtil.getCurrUser() != null) {
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iOrganizationService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑通知公告信息
     */
    @Override
    @LogRecord(name = "组织机构--修改", type = "")
    public ReturnData<Object> edit(Organization entity, String accessToken) throws Exception {
        iOrganizationService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除通知公告信息
     */
    @Override
    @LogRecord(name = "组织机构--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {

        for (String id : ids) {
            iOrganizationService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取通知公告信息
     */
    @Override
    public ReturnData<Organization> getById(String id) {

        Organization entity = iOrganizationService.getById(id);
        return new ReturnData<Organization>().ok(entity);
    }

    @GetMapping(value = "/getYuanById")
    @ApiOperation(value = "获得院列表", notes = "获得院列表")
    public ReturnData<Object> getYuans() {
        QueryWrapper<Organization> queryWrapper = new QueryWrapper<Organization>();
        queryWrapper.eq("org_type", 1);
        List<Organization> entity = iOrganizationService.list(queryWrapper);
        return new ReturnData<Object>().ok(entity);
    }

    @GetMapping(value = "/getxis/{id}")
    @ApiOperation(value = "根据院id获得系列表", notes = "根据院id获得系列表")
    public ReturnData<Object> getxis(@PathVariable String id) {
        QueryWrapper<Organization> queryWrapper = new QueryWrapper<Organization>();
        queryWrapper.eq("org_type", 2);
        if (StringUtils.isNotBlank(id) && !id.equals("0")) {
            queryWrapper.eq("org_pid", id);
        }

        List<Organization> entity = iOrganizationService.list(queryWrapper);
        return new ReturnData<Object>().ok(entity);
    }

    @GetMapping(value = "/getzhuanyes/{id}")
    @ApiOperation(value = "根据系id获得专业列表", notes = "根据系id获得专业列表")
    public ReturnData<Object> getzhuanyes(@PathVariable String id) {
        QueryWrapper<Organization> queryWrapper = new QueryWrapper<Organization>();
        queryWrapper.eq("org_type", 3);
        if (StringUtils.isNotBlank(id) && !id.equals("0")) {
            queryWrapper.eq("org_pid", id);
        }

        List<Organization> entity = iOrganizationService.list(queryWrapper);
        return new ReturnData<Object>().ok(entity);
    }

    @Override
    public ReturnData<Organization> getDetailById(String id) {
        return null;
    }

}
