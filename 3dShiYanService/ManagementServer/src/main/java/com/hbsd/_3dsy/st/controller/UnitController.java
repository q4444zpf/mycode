package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.entity.Unit;
import com.hbsd._3dsy.st.service.IClassService;
import com.hbsd._3dsy.st.service.IUnitService;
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
 *  前端控制器   单位管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@Api(tags = {"单位管理"})
@RequestMapping("/st/unit")
public class UnitController implements BaseController<Unit> {

    @Autowired
    IUnitService iUnitService;

    @Autowired
    SecurityUtil securityUtil;


    /*
    查询全部年级信息
     */
    @Override
    @LogRecord(name = "单位管理--查看分页", type = "")
    public ReturnData<IPage<Unit>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Unit> ipage = iUnitService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Unit>>().ok(ipage);
    }

    /*
    添加年级信息
     */
    @Override
    @LogRecord(name = "年级管理--添加", type = "")
    public ReturnData<Object> add(Unit entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        iUnitService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑年级信息
     */
    @Override
    @LogRecord(name = "年级管理--修改", type = "")
    public ReturnData<Object> edit(Unit entity, String accessToken) throws Exception {
        iUnitService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除年级信息
     */
    @Override
    @LogRecord(name = "年级管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iUnitService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id查询年级信息
     */
    @Override
    public ReturnData<Unit> getById(String id) {
        Unit entity = iUnitService.getById(id);
        return new ReturnData<Unit>().ok(entity);
    }

    @GetMapping( "/getClasses")
    @ApiOperation(value = "查询年级列表")
    public ReturnData<List<Unit>> getClasses(){
        List<Unit> classEntity = iUnitService.list();
        return new ReturnData<List<Unit>>().ok(classEntity);

    }
    @Override
    public ReturnData<Unit> getDetailById(String id) {
        return null;
    }
}
