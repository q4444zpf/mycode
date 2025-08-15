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
import com.hbsd._3dsy.st.entity.Curriculum;
import com.hbsd._3dsy.st.entity.Organization;
import com.hbsd._3dsy.st.entity.Procourses;
import com.hbsd._3dsy.st.service.ICurriculumService;
import com.hbsd._3dsy.st.service.IProcoursesService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器   课程管理--专业课程
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/procourses")
@Api(tags = {"专业课程"})
public class ProcoursesController implements BaseController<Procourses> {

    @Autowired
    SecurityUtil securityUtil;

    @Autowired
    IProcoursesService iProcoursesService;
    @Autowired
    ICurriculumService iCurriculumService;

    /*
    查询全部专业课程信息
     */
    @Override
    @LogRecord(name = "专业课程--查看分页", type = "")
    public ReturnData<IPage<Procourses>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Procourses> ipage = iProcoursesService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Procourses>>().ok(ipage);
    }
    @GetMapping(value = "/HuiZongPage")
    @ApiOperation(value = "获得课程汇总", notes = "获得课程汇总")
    public ReturnData<IPage<Procourses>> HuiZongPage(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        IPage<Procourses> ipage = iProcoursesService.HuiZongPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Procourses>>().ok(ipage);
    }
    @GetMapping(value = "/HuiZongs")
    @ApiOperation(value = "获得首页课程汇总", notes = "获得课程汇总")
    public ReturnData<List<Procourses>> HuiZongs(@RequestParam Map<String, String> searchVo, @RequestHeader String accessToken) {
        List<Procourses> ipage = iProcoursesService.HuiZongs(searchVo, accessToken);
        return new ReturnData<List<Procourses>>().ok(ipage);
    }
    /*
    添加专业课程信息
     */
    @Override
    @LogRecord(name = "专业课程--添加", type = "")
    public ReturnData<Object> add(Procourses entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        //添加创建人
        if(securityUtil.getCurrUser() != null ){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        iProcoursesService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    修改专业课程信息
     */
    @Override
    @LogRecord(name = "专业课程--修改", type = "")
    public ReturnData<Object> edit(Procourses entity, String accessToken) throws Exception {
        iProcoursesService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    批量删除专业课程信息
     */
    @Override
    @LogRecord(name = "专业课程--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iProcoursesService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过专业课程id，查询专业课程信息
     */
    @Override
    public ReturnData<Procourses> getById(String id) {
        Procourses procourses = iProcoursesService.getById(id);
        return new ReturnData<Procourses>().ok(procourses);
    }
    @PostMapping(value = "/getCurrforPro")
    @ApiOperation(value = "获得课程列表", notes = "获得专业列表")
    public ReturnData<Object> getProcourses(@RequestBody Procourses procourses) {
        QueryWrapper<Procourses> queryWrapper = new QueryWrapper<Procourses>();
        if(StringUtils.isNotBlank(procourses.getOrgId())) {
            queryWrapper.eq("org_id", procourses.getOrgId());
        }
        if(StringUtils.isNotBlank(procourses.getClassId())) {
            queryWrapper.eq("class_id", procourses.getClassId());
        }
        if(StringUtils.isNotBlank(procourses.getTermId())) {
            queryWrapper.eq("term_id", procourses.getTermId());
        }
        List<Procourses> list = iProcoursesService.list(queryWrapper);
        List<Curriculum>  curriculumList=new ArrayList<>();
        list.forEach(item->{
            Curriculum tmp=iCurriculumService.getById(item.getCurrId());
            curriculumList.add (tmp);
        });
        return new ReturnData<Object>().ok(curriculumList);
    }

    /*
    通过id关联查询专业课程信息
     */
    @Override
    public ReturnData<Procourses> getDetailById(String id) {
        return null;
    }
}
