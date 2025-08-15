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
import com.hbsd._3dsy.st.entity.Expercategory;
import com.hbsd._3dsy.st.entity.Organization;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.service.IExpercategoryService;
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
 *  前端控制器  实验类别
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/expercategory")
@Api(tags = {"实验类别"})
public class ExpercategoryController implements BaseController<Expercategory> {

    @Autowired
    IExpercategoryService iExpercategoryService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部实验类别信息
     */
    @Override
    @LogRecord(name = "实验类别--查看分页", type = "")
    public ReturnData<IPage<Expercategory>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Expercategory> ipage = iExpercategoryService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Expercategory>>().ok(ipage);
    }

    /*
    添加实验类别信息
     */
    @Override
    @LogRecord(name = "实验类别--添加", type = "")
    public ReturnData<Object> add(Expercategory entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iExpercategoryService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑实验类别信息
     */
    @Override
    @LogRecord(name = "实验类别--修改", type = "")
    public ReturnData<Object> edit(Expercategory entity, String accessToken) throws Exception {
        iExpercategoryService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }
    @GetMapping(value = "/getgorys")
    @ApiOperation(value = "获得实验类别列表", notes = "获得实验类别列表")
    public ReturnData<Object> getzhuanyes() {
        QueryWrapper<Expercategory> queryWrapper = new QueryWrapper<Expercategory>();
        queryWrapper.eq("state", 1);
        List<Expercategory> entity = iExpercategoryService.list(queryWrapper);
        return new ReturnData<Object>().ok(entity);
    }
    /*
    通过多个id，批量删除实验类别信息
     */
    @Override
    @LogRecord(name = "实验类别--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iExpercategoryService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取实验类别信息
     */
    @Override
    public ReturnData<Expercategory> getById(String id) {
        Expercategory entity = iExpercategoryService.getById(id);
        return new ReturnData<Expercategory>().ok(entity);
    }

    @Override
    public ReturnData<Expercategory> getDetailById(String id) {
        return null;
    }
}
