package com.hbsd._3dsy.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import com.hbsd._3dsy.common.BaseEntity;
import javax.validation.Valid;
import java.util.Date;
import java.util.Map;


public interface BaseController<Entity extends BaseEntity> {

    @GetMapping( "/getPage")
    @ApiOperation(value = "连表多条件分页查询")
    public  abstract ReturnData<IPage<Entity>>  getPage(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) throws Exception;

    @PostMapping( "/add")
    @ApiOperation(value = "保存数据")
    ReturnData<Object> add(@Valid @RequestBody Entity entity, @RequestHeader("accessToken") String accessToken);


    @PostMapping( "/edit")
    @ApiOperation(value = "更新数据")

    ReturnData<Object> edit(@Valid @RequestBody Entity entity, @RequestHeader("accessToken") String accessToken) throws Exception;


    @DeleteMapping( "/delAllByIds/{ids}")
    @ApiOperation(value = "批量通过ids删除")
    ReturnData<Object> delByIds(@PathVariable("ids") String[] ids);
    // --根据id,获取信息
    @GetMapping( "/getById/{id}")
    @ApiOperation(value = "通过id获取")
    ReturnData<Entity> getById(
            @PathVariable("id") String id);

    @GetMapping( "/getDetailById/{id}")
    @ApiOperation(value = "通过id获取")
    ReturnData<Entity> getDetailById(@PathVariable("id") String id);
}
