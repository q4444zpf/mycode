package com.hbsd._3dsy.st.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;

import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Operationlog;
import com.hbsd._3dsy.st.service.IOperationlogService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;


/**
 * <p>
 * 操作日志 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-10-20
 */
@Api(tags = {"操作日志"})
@RestController
@RequestMapping("/operationlog")
public class OperationlogController {
    @Autowired
    SecurityUtil securityUtil;

    @Autowired
    IOperationlogService iOperationlogService;

    @RequestMapping(value = "/getPage", method = RequestMethod.GET)
    @ApiOperation(value = "连表多条件分页查询")
    @LogRecord(name = "操作日志--查看分页", type = "")
    public ReturnData<IPage<Operationlog>> getPage(@RequestParam Map<String, String> searchVo,
                                                   @ModelAttribute PageVo pageVo) {
        if (searchVo == null) {
            searchVo = new HashMap<>();
        }
        IPage<Operationlog> ipage = iOperationlogService.findPage(searchVo, pageVo);
        return new ReturnData<IPage<Operationlog>>().ok(ipage);
    }

    @LogRecord(name = "操作日志--删除", type = "")
    @RequestMapping(value = "/delByIds/{ids}", method = RequestMethod.DELETE)
    @ApiOperation(value = "删除")
    public ReturnData<Object> delByIds(@PathVariable String[] ids) {
        for (String id : ids) {
            iOperationlogService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    @RequestMapping(value = "/getById/{id}", method = RequestMethod.GET)
    @ApiOperation(value = "根据ID查询详情")
    public ReturnData<Operationlog> getById(@PathVariable String id) {
        Operationlog operationlog = iOperationlogService.getById(id);
        return new ReturnData<Operationlog>().ok(operationlog);
    }
}
