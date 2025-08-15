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
import com.hbsd._3dsy.st.entity.Experiment;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.entity.TestPage;
import com.hbsd._3dsy.st.service.IExperimentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器  实验管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/experiment")
@Api(tags = {"实验管理"})
public class ExperimentController implements BaseController<Experiment> {

    @Autowired
    IExperimentService iExperimentService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询实验管理信息
     */
    @Override
    @LogRecord(name = "实验管理--查看分页", type = "")
    public ReturnData<IPage<Experiment>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) throws Exception {
        IPage<Experiment> ipage = iExperimentService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Experiment>>().ok(ipage);

    }
    @GetMapping(value = "/HuiZongPage")
    @ApiOperation(value = "获得实验汇总", notes = "获得实验汇总")
    public ReturnData<IPage<Experiment>> HuiZongPage(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) throws Exception {
        IPage<Experiment> ipage = iExperimentService.HuiZongPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Experiment>>().ok(ipage);

    }
    @GetMapping(value = "/HuiZongs")
    @ApiOperation(value = "首页获得实验汇总", notes = "首页获得实验汇总")
    public ReturnData<List<Experiment>> HuiZongs(@RequestParam Map<String, String> searchVo,  @RequestHeader String accessToken) throws Exception {
        List<Experiment> ipage = iExperimentService.HuiZongs(searchVo,accessToken);
        return new ReturnData<List<Experiment>>().ok(ipage);

    }
    @GetMapping(value = "/yHuiZongs")
    @ApiOperation(value = "首页根据院获得实验汇总", notes = "首页根据院获得实验汇总")
    public ReturnData<List<Experiment>> yHuiZongs(@RequestParam Map<String, String> searchVo,  @RequestHeader String accessToken) throws Exception {
        List<Experiment> ipage = iExperimentService.yHuiZongs(searchVo,accessToken);
        return new ReturnData<List<Experiment>>().ok(ipage);

    }

    /*
    添加实验管理信息
     */
    @Override
    @LogRecord(name = "实验管理--添加", type = "")
    public ReturnData<Object> add(Experiment entity, String accessToken) {
        QueryWrapper<Experiment> experimentQueryWrapper=new QueryWrapper<Experiment>();
        experimentQueryWrapper.eq("exper_name",entity.getExperlink());
        List<Experiment> experiments=iExperimentService.list(experimentQueryWrapper);
        if(experiments.size()<=0) {
            //添加创建时间
            entity.setCreateTime(new Date());

            //添加创建人
            if (securityUtil.getCurrUser() != null) {
                String currentUserId = securityUtil.getCurrUser().getId();
                entity.setCreateUser(currentUserId);
            }

            //保存
            iExperimentService.save(entity);

            return new ResultUtil<Object>().setSuccessMsg("添加成功");
        }else{
            return new ResultUtil<Object>().setErrorMsg("实验名不能重复");
        }
    }

    /*
    编辑实验管理信息
     */
    @Override
    @LogRecord(name = "实验管理--修改", type = "")
    public ReturnData<Object> edit(Experiment entity, String accessToken) throws Exception {

            iExperimentService.updateById(entity);
            return new ResultUtil<Object>().setSuccessMsg("修改成功");

    }

    /*
    通过多个id，批量删除实验管理信息
     */
    @Override
    @LogRecord(name = "实验管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iExperimentService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取实验管理信息
     */
    @Override
    public ReturnData<Experiment> getById(String id) {
        Experiment entity = iExperimentService.getById(id);
        return new ReturnData<Experiment>().ok(entity);
    }
    @PostMapping(value = "/getExperiments")
    @ApiOperation(value = "根据实验列表", notes = "根据实验列表")
    public ReturnData<Object> getExperiments(@RequestBody Experiment experiment) {
        QueryWrapper<Experiment> queryWrapper = new QueryWrapper<Experiment>();
        if(StringUtils.isNotBlank(experiment.getClassId()))
            queryWrapper.eq("class_id", experiment.getClassId());
        if(StringUtils.isNotBlank(experiment.getCurrId()))
            queryWrapper.eq("curr_id", experiment.getCurrId());
        if(StringUtils.isNotBlank(experiment.getOrgId()))
            queryWrapper.eq("org_id", experiment.getOrgId());
        if(StringUtils.isNotBlank(experiment.getOrgXiId()))
            queryWrapper.eq("org_xi_id", experiment.getOrgXiId());
        if(StringUtils.isNotBlank(experiment.getOrgYuanId()))
            queryWrapper.eq("org_yuan_id", experiment.getOrgYuanId());
        queryWrapper.eq("state", 1);
        List<Experiment> entity = iExperimentService.list(queryWrapper);
        return new ReturnData<Object>().ok(entity);
    }
    @PostMapping(value = "/inportReviewExcel")
    @ApiOperation(value = "上传实验附件", notes = "上传实验附件")
    public ReturnData<Object> inportReviewExcel(MultipartFile file, HttpServletRequest request) {
       String result=iExperimentService.inportReviewExcel(file,request);
        if(result.equals("ok"))
            return new ResultUtil<Object>().setSuccessMsg("上传成功");
       else
            return new ResultUtil<Object>().setSuccessMsg("上传失败");
    }

    @Override
    public ReturnData<Experiment> getDetailById(String id) {
        return null;
    }
}
