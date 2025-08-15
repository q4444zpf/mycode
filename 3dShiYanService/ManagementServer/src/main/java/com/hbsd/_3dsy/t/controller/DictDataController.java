package com.hbsd._3dsy.t.controller;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.t.entity.Dict;
import com.hbsd._3dsy.t.entity.DictData;
import com.hbsd._3dsy.t.service.IDictDataService;
import com.hbsd._3dsy.t.service.IDictService;
import com.hbsd._3dsy.t.service.IFileService;
import com.hbsd._3dsy.t.vo.DictDataTreeVo;
import com.hbsd._3dsy.t.vo.DictDataVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@RestController
@RequestMapping("/t/dict-data")
@Api(tags = {"字典数据管理"})
public class DictDataController {
    @Autowired
    private IDictService dictService;

    @Autowired
    private IDictDataService dictDataService;

    @Autowired
    private IFileService fileService;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @RequestMapping(value = "/getByCondition", method = RequestMethod.GET)
    @ApiOperation(value = "多条件分页获取用户列表")
    public ReturnData<IPage<DictData>> getByCondition(@ModelAttribute DictData dictData,
                                                      @ModelAttribute PageVo pageVo) {

        IPage<DictData> page = dictDataService.findByCondition(dictData, PageUtil.initPage(pageVo));
        page.getRecords().forEach(o -> {
            String parentId = o.getParentId();
            if (StrUtil.isNotBlank(parentId)) {
                DictData parent = dictDataService.getById(parentId);
                if (parent != null) {
                    o.setParentTitle(parent.getTitle());
                }
            }

        });
        return new ResultUtil<IPage<DictData>>().setData(page);
    }

    @RequestMapping(value = "/getPage", method = RequestMethod.GET)
    @ApiOperation(value = "连表多条件分页获取")
    public ReturnData<IPage> getDictDataPage(@ModelAttribute SearchVo searchVo,
                                             @ModelAttribute PageVo pageVo) {
        IPage<DictDataVo> ipage = dictDataService.findPage(searchVo, PageUtil.initPage(pageVo));
        List<DictDataVo> a = ipage.getRecords();
        return new ReturnData<IPage>().ok(ipage);
    }

    @RequestMapping(value = "/get/{id}", method = RequestMethod.GET)
    @ApiOperation(value = "通过id获取")
    public ReturnData<DictData> get(@PathVariable String id) {
        DictData dictData = dictDataService.getById(id);
        return new ReturnData<DictData>().ok(dictData);
    }


    @RequestMapping(value = "/getByType/{type}", method = RequestMethod.GET)
    @ApiOperation(value = "通过类型获取")
    public ReturnData<Object> getByType(@PathVariable String type) {

        Dict dict = dictService.findByType(type);
        if (dict == null) {
            return new ResultUtil<Object>().setErrorMsg("字典类型Type不存在");
        }
        List<DictData> list = dictDataService.findByDictId(dict.getId());
        return new ResultUtil<Object>().setData(list);
    }


    @RequestMapping(value = "/getDictDataById/{id}", method = RequestMethod.GET)
    @ApiOperation(value = "通过Id获取")
    @Cacheable(key = "#id")
    public ReturnData<DictData> getDictDataById(@PathVariable String id) {
        DictData dictData = dictDataService.getById(id);
        return new ResultUtil<DictData>().setData(dictData);
    }

    @RequestMapping(value = "/getDictDataByPid/{pid}", method = RequestMethod.GET)
    @ApiOperation(value = "通过pId获取,所有子id")
    public ReturnData<List<DictData>> getDictDataByPid(@PathVariable String pid) {
        List<DictData> dictData = dictDataService.findByParentIdAndStatusOrderBySortOrder(pid);
        return new ResultUtil<List<DictData>>().setData(dictData);
    }

    @RequestMapping(value = "/add", method = RequestMethod.POST)
    @ApiOperation(value = "添加")
    @LogRecord(name = "字典数据管理--添加", type = "")
    public ReturnData<Object> add(@ModelAttribute DictData dictData) {

        Dict dict = dictService.getById(dictData.getDictId());
        if (dict == null) {
            return new ResultUtil<Object>().setErrorMsg("字典类型id不存在");
        }
        dictDataService.save(dictData);
        // 删除缓存
        redisTemplate.delete("dictData::" + dict.getType());
        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ApiOperation(value = "编辑")
    @LogRecord(name = "字典数据管理--编辑", type = "")
    public ReturnData<Object> edit(@ModelAttribute DictData dictData) {

        dictDataService.updateById(dictData);
        // 删除缓存
        Dict dict = dictService.getById(dictData.getDictId());
        redisTemplate.delete("dictData::" + dict.getType());
        return new ResultUtil<Object>().setSuccessMsg("编辑成功");
    }

    @RequestMapping(value = "/delByIds/{ids}", method = RequestMethod.DELETE)
    @ApiOperation(value = "批量通过id删除")
    @LogRecord(name = "字典数据管理--删除单个", type = "")
    public ReturnData<Object> delByIds(@PathVariable String[] ids) {

        for (String id : ids) {
            DictData dictData = dictDataService.getById(id);
            Dict dict = dictService.getById(dictData.getDictId());
            dictDataService.removeById(id);
            // 删除缓存
            redisTemplate.delete("dictData::" + dict.getType());
        }
        return new ResultUtil<Object>().setSuccessMsg("批量通过id删除数据成功");
    }

    @RequestMapping(value = "/getTreeByType/{type}", method = RequestMethod.GET)
    @ApiOperation(value = "通过类型获取")
    public ReturnData<List<DictDataTreeVo>> getTreeByType(@PathVariable String type) {

        Dict dict = dictService.findByType(type);
        if (dict == null) {
            return new ResultUtil<List<DictDataTreeVo>>().setErrorMsg("字典类型Type不存在");
        }
        List<DictDataTreeVo> treeList = new ArrayList<>();
        List<DictData> list = dictDataService.findByDictId(dict.getId());
        list.forEach(o -> {
            if (o.getDictLevel() == 1) {
                DictDataTreeVo vo = new DictDataTreeVo();
                BeanUtil.copyProperties(o, vo);
                List<DictDataTreeVo> children = getChildren(vo, list);
                vo.setChildren(children);
                treeList.add(vo);
            }
        });


        return new ResultUtil<List<DictDataTreeVo>>().setData(treeList);
    }

    private List<DictDataTreeVo> getChildren(DictDataTreeVo me, List<DictData> list) {
        List<DictDataTreeVo> treeList = new ArrayList<DictDataTreeVo>();
        list.forEach(o -> {
            if (StrUtil.isNotBlank(o.getParentId()) && o.getParentId().equals(me.getId())) {
                DictDataTreeVo vo = new DictDataTreeVo();
                BeanUtil.copyProperties(o, vo);
                List<DictDataTreeVo> children = getChildren(vo, list);
                vo.setChildren(children);
                treeList.add(vo);
            }
        });
        return treeList;
    }

    @RequestMapping(value = "/getByDictDataId/{id}", method = RequestMethod.GET)
    @ApiOperation(value = "通过dict_id获取")
    public ReturnData<List<DictData>> getByDictDataId(@PathVariable String id) {
        List<DictData> dictDataList = dictDataService.getByDictDataId(id);
        return new ResultUtil<List<DictData>>().setData(dictDataList);
    }
}
