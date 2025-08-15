package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Notice;
import com.hbsd._3dsy.st.entity.Resources;
import com.hbsd._3dsy.st.service.IResourcesService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器  教学资源管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/resources")
@Api(tags = {"教学资源管理"})
public class ResourcesController implements BaseController<Resources> {

    @Autowired
    IResourcesService iResourcesService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部教学资源信息
     */
    @Override
    public ReturnData<IPage<Resources>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Resources> ipage = iResourcesService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Resources>>().ok(ipage);
    }

    /*
    添加教学资源信息
     */
    @Override
    public ReturnData<Object> add(Resources entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }


        //保存
        iResourcesService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑教学资源信息
     */
    @Override
    public ReturnData<Object> edit(Resources entity, String accessToken) throws Exception {
        iResourcesService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除教学资源信息
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iResourcesService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，查询教学资源信息
     */
    @Override
    public ReturnData<Resources> getById(String id) {
        Resources entity = iResourcesService.getById(id);
        return new ReturnData<Resources>().ok(entity);
    }
    @GetMapping(value = "/getResourcess")
    @ApiOperation(value = "获得教学资源列表", notes = "获得教学资源列表")
    public ReturnData<Object> getResourcess() {
        QueryWrapper<Resources> queryWrapper = new QueryWrapper<Resources>();
        queryWrapper.eq("state",1);
        queryWrapper.orderByDesc("create_time");
        List<Resources> entity = iResourcesService.list(queryWrapper);
        return new ReturnData<Object>().ok(entity);
    }

    @Override
    public ReturnData<Resources> getDetailById(String id) {
        return null;
    }
}
