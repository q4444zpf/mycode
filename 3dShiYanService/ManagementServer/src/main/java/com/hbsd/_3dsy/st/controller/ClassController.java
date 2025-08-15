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
import com.hbsd._3dsy.st.service.IClassService;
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
 *  前端控制器   年级管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@Api(tags = {"年级管理"})
@RequestMapping("/st/class")
public class ClassController implements BaseController<Class> {

    @Autowired
    IClassService iClassService;

    @Autowired
    SecurityUtil securityUtil;


    /*
    查询全部年级信息
     */
    @Override
    @LogRecord(name = "年级管理--查看分页", type = "")
    public ReturnData<IPage<Class>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Class> ipage = iClassService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Class>>().ok(ipage);
    }

    /*
    添加年级信息
     */
    @Override
    @LogRecord(name = "年级管理--添加", type = "")
    public ReturnData<Object> add(Class entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        iClassService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑年级信息
     */
    @Override
    @LogRecord(name = "年级管理--修改", type = "")
    public ReturnData<Object> edit(Class entity, String accessToken) throws Exception {
        iClassService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除年级信息
     */
    @Override
    @LogRecord(name = "年级管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iClassService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id查询年级信息
     */
    @Override
    public ReturnData<Class> getById(String id) {
        Class entity = iClassService.getById(id);
        return new ReturnData<Class>().ok(entity);
    }

    @GetMapping( "/getClasses")
    @ApiOperation(value = "查询年级列表")
    public ReturnData<List<Class>> getClasses(){
        List<Class> classEntity = iClassService.list();
        return new ReturnData<List<Class>>().ok(classEntity);

    }
    @Override
    public ReturnData<Class> getDetailById(String id) {
        return null;
    }
}
