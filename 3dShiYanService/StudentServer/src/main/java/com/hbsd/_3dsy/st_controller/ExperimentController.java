package com.hbsd._3dsy.st_controller;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Expercategory;
import com.hbsd._3dsy.st.entity.Experiment;
import com.hbsd._3dsy.st.service.IExperimentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    public ReturnData<IPage<Experiment>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) throws Exception {

        if(StrUtil.isNotBlank(searchVo.get("id"))){
            Experiment temp=new Experiment();
            temp.setId(searchVo.get("id"));
            Experiment experiment=iExperimentService.getById(temp.getId());
            experiment.setViewNum(experiment.getViewNum()+1);
            iExperimentService.updateById(experiment);

        }
        IPage<Experiment> ipage = iExperimentService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Experiment>>().ok(ipage);

    }

    /*
    添加实验管理信息
     */
    @Override
    public ReturnData<Object> add(Experiment entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iExperimentService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑实验管理信息
     */
    @Override
    public ReturnData<Object> edit(Experiment entity, String accessToken) throws Exception {
        iExperimentService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除实验管理信息
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iExperimentService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }
    @GetMapping(value = "/getExperiments")
    @ApiOperation(value = "获得推荐实验", notes = "获得推荐实验")
    public ReturnData<Object> getExperiments(@RequestBody Experiment experiment) {
        QueryWrapper<Experiment> queryWrapper = new QueryWrapper<Experiment>();
        queryWrapper.eq("is_recommend", experiment.getIsRecommend());
        queryWrapper.eq("state", 1);
        List<Experiment> entity = iExperimentService.list(queryWrapper);
        return new ReturnData<Object>().ok(entity);
    }

    /*
    通过id，获取实验管理信息
     */
    @Override
    public ReturnData<Experiment> getById(String id) {
        Experiment entity = iExperimentService.getById(id);
        return new ReturnData<Experiment>().ok(entity);
    }

    @Override
    public ReturnData<Experiment> getDetailById(String id) {
        return null;
    }
}
