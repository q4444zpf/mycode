package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Experiment;
import com.hbsd._3dsy.st.entity.Score;
import com.hbsd._3dsy.st.service.IExperimentService;
import com.hbsd._3dsy.st.service.IScoreService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/score")
@Api(tags = {"评分表"})
public class ScoreController implements BaseController<Score> {
    @Autowired
    IScoreService iScoreService;
    @Autowired
    IExperimentService iExperimentService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部教学资源信息
     */
    @Override
    public ReturnData<IPage<Score>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Score> ipage = iScoreService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Score>>().ok(ipage);
    }

    /*
    添加教学资源信息
     */
    @Override
    public ReturnData<Object> add(Score entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
       //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        if(entity.getSourceType()==2) {
            Experiment experiment = iExperimentService.getById(entity.getSourceId());
            experiment.setScore(entity.getScore());
            iExperimentService.updateById(experiment);
        }


        //保存
        iScoreService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑教学资源信息
     */
    @Override
    public ReturnData<Object> edit(Score entity, String accessToken) throws Exception {
        iScoreService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除教学资源信息
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iScoreService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，查询教学资源信息
     */
    @Override
    public ReturnData<Score> getById(String id) {
        Score entity = iScoreService.getById(id);
        return new ReturnData<Score>().ok(entity);
    }

    @PostMapping( "/getScores")
    @ApiOperation(value = "查询评分列表")
    public ReturnData<List<Score>> getComments(@RequestBody Score score) {
        QueryWrapper<Score> queryWrapper = new QueryWrapper<Score>();
        if(StringUtils.isNotBlank(score.getCreateUser())){
            queryWrapper.eq("create_user", score.getCreateUser());
        }
        if(StringUtils.isNotBlank(score.getSourceId())){
            queryWrapper.eq("source_id", score.getSourceId());
        }
        queryWrapper.orderByDesc("create_time");
        queryWrapper.eq("state", 1);
        queryWrapper.eq("deleted", 0);
        List<Score> TermEntity = iScoreService.list(queryWrapper);
        return new ReturnData<List<Score>>().ok(TermEntity);
    }

    @Override
    public ReturnData<Score> getDetailById(String id) {
        return null;
    }

}
