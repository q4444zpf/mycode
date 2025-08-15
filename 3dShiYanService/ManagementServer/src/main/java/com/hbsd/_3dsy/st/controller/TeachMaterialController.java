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
import com.hbsd._3dsy.st.entity.Organization;
import com.hbsd._3dsy.st.entity.TeachMaterial;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.service.ITeachMaterialService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器  教材管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/teach-material")
@Api(tags = {"教材管理"})
public class TeachMaterialController implements BaseController<TeachMaterial> {

    @Autowired
    ITeachMaterialService iTeachMaterialService;

    @Autowired
    SecurityUtil securityUtil;
    /*
    查询全部教材
     */
    @Override
    @LogRecord(name = "教材管理--查看分页", type = "")
    public ReturnData<IPage<TeachMaterial>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<TeachMaterial> ipage = iTeachMaterialService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<TeachMaterial>>().ok(ipage);
    }
    @GetMapping( "/HuiZongPage")
    @ApiOperation(value = "查询资源列表")
    public ReturnData<IPage<TeachMaterial>> HuiZongPage(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        IPage<TeachMaterial> ipage = iTeachMaterialService.HuiZongPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<TeachMaterial>>().ok(ipage);
    }
    @GetMapping( "/HuiZongs")
    @ApiOperation(value = "查询首页资源汇总")
    public ReturnData<List<TeachMaterial>> HuiZongPage(@RequestParam Map<String, String> searchVo, @RequestHeader String accessToken) {
        List<TeachMaterial> ipage = iTeachMaterialService.HuiZongs(searchVo,accessToken);
        return new ReturnData<List<TeachMaterial>>().ok(ipage);
    }

    /*
    添加教材
     */
    @Override
    @LogRecord(name = "教材管理--添加", type = "")
    public ReturnData<Object> add(TeachMaterial entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser((currentUserId));
        }
        iTeachMaterialService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑教材信息
     */
    @Override
    @LogRecord(name = "教材管理--修改", type = "")
    public ReturnData<Object> edit(TeachMaterial entity, String accessToken) throws Exception {
        iTeachMaterialService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除教材信息
     */
    @Override
    @LogRecord(name = "教材管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iTeachMaterialService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }
    @PostMapping( "/getTeachMatherials")
    @ApiOperation(value = "查询教材列表")
    public ReturnData<List<TeachMaterial>> getTerms(@RequestBody TeachMaterial teachMaterial) {
        QueryWrapper<TeachMaterial> queryWrapper = new QueryWrapper<TeachMaterial>();
        if(StringUtils.isNotBlank(teachMaterial.getOrgId()))
            queryWrapper.eq("org_id", teachMaterial.getOrgId());
        if(StringUtils.isNotBlank(teachMaterial.getClassId()))
            queryWrapper.eq("class_id", teachMaterial.getClassId());
        if(StringUtils.isNotBlank(teachMaterial.getCurrId()))
            queryWrapper.eq("curr_id", teachMaterial.getCurrId());
        if(StringUtils.isNotBlank(teachMaterial.getTermId()))
            queryWrapper.eq("term_id", teachMaterial.getTermId());
        queryWrapper.eq("state", 1);
        List<TeachMaterial> TermEntity = iTeachMaterialService.list(queryWrapper);
        return new ReturnData<List<TeachMaterial>>().ok(TermEntity);
    }

    /*
    通过id获取教材
     */
    @Override
    public ReturnData<TeachMaterial> getById(String id) {
        TeachMaterial entity = iTeachMaterialService.getById(id);
        return new ReturnData<TeachMaterial>().ok(entity);
    }

    @Override
    public ReturnData<TeachMaterial> getDetailById(String id) {
        return null;
    }
}
