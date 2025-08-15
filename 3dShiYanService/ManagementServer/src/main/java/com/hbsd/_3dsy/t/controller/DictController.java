package com.hbsd._3dsy.t.controller;


import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.t.entity.Dict;
import com.hbsd._3dsy.t.entity.DictData;
import com.hbsd._3dsy.t.service.IDictDataService;
import com.hbsd._3dsy.t.service.IDictService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@RestController
@RequestMapping("/t/dict")
@Api(tags = {"字典管理"})
public class DictController {
    @Autowired
    private IDictService dictService;

    @Autowired
    private IDictDataService dictDataService;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @RequestMapping(value = "/getAll", method = RequestMethod.GET)
    @ApiOperation(value = "获取全部数据")
    public ReturnData<List<Dict>> getAll() {

        List<Dict> list = dictService.findAllOrderBySortOrder();
        return new ResultUtil<List<Dict>>().setData(list);
    }

    @RequestMapping(value = "/add", method = RequestMethod.POST)
    @ApiOperation(value = "添加")
    @LogRecord(name = "字典管理--添加", type = "")
    public ReturnData<Object> add(@ModelAttribute Dict dict) {

        if (dictService.findByType(dict.getType()) != null) {
            return new ResultUtil<Object>().setErrorMsg("字典类型Type已存在");
        }
        dictService.save(dict);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ApiOperation(value = "编辑")
    @LogRecord(name = "字典管理--编辑", type = "")
    public ReturnData<Object> edit(@ModelAttribute Dict dict) {

        Dict old = dictService.getById(dict.getId());
        // 若type修改判断唯一
        if (!old.getType().equals(dict.getType()) && dictService.findByType(dict.getType()) != null) {
            return new ResultUtil<Object>().setErrorMsg("字典类型Type已存在");
        }
        dictService.updateById(dict);
        return new ResultUtil<Object>().setSuccessMsg("编辑成功");
    }

    @RequestMapping(value = "/delByIds/{id}", method = RequestMethod.DELETE)
    @ApiOperation(value = "通过id删除")
    @LogRecord(name = "字典管理--删除单个", type = "")
    public ReturnData<Object> delAllByIds(@PathVariable String id) {


        Dict dict = dictService.getById(id);
        dictService.removeById(id);
        dictDataService.deleteByDictId(id);
        // 删除缓存
        redisTemplate.delete("dictData::" + dict.getType());
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    @RequestMapping(value = "/search", method = RequestMethod.GET)
    @ApiOperation(value = "搜索字典")
    public ReturnData<List<Dict>> searchPermissionList(@RequestParam String key) {

        List<Dict> list = dictService.findByTitleOrTypeLike(key);
        return new ResultUtil<List<Dict>>().setData(list);
    }

    @RequestMapping(value = "/searchParent", method = RequestMethod.GET)
    @ApiOperation(value = "搜索字典")
    public ReturnData<List<Dict>> searchByList(@RequestParam String key) {

        List<Dict> list = dictService.findByDescription(key);
        return new ResultUtil<List<Dict>>().setData(list);
    }

    @RequestMapping(value = "/searchByDitcIdAndTitle", method = RequestMethod.GET)
    @ApiOperation(value = "搜索字典")
    public List<DictData> searchByDitcIdAndTitle(@RequestParam String dictId, @RequestParam String title) {
        return dictDataService.findByDictIdAndTitleLike(dictId, title);
    }
}
