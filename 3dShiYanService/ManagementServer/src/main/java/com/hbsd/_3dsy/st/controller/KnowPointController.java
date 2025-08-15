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
import com.hbsd._3dsy.st.entity.Chapter;
import com.hbsd._3dsy.st.entity.KnowPoint;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.service.IKnowPointService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器  知识点管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/know-point")
@Api(tags = {"知识点"})
public class KnowPointController implements BaseController<KnowPoint> {

    @Autowired
    IKnowPointService iKnowPointService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询知识点全部信息 *
     */
    @Override
    @LogRecord(name = "知识点管理--查看分页", type = "")
    public ReturnData<IPage<KnowPoint>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<KnowPoint> ipage = iKnowPointService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<KnowPoint>>().ok(ipage);
    }

    /*
    添加知识点信息
     */
    @Override
    @LogRecord(name = "知识点管理--添加", type = "")
    public ReturnData<Object> add(KnowPoint entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iKnowPointService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑知识点信息
     */
    @Override
    @LogRecord(name = "知识点管理--修改", type = "")
    public ReturnData<Object> edit(KnowPoint entity, String accessToken) throws Exception {
        iKnowPointService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除知识点信息
     */
    @Override
    @LogRecord(name = "知识点管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iKnowPointService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }
    @PostMapping( "/getknowPoints")
    @ApiOperation(value = "查询知识点列表")
    public ReturnData<List<KnowPoint>> getknowPoints(@RequestBody KnowPoint knowPoint) {
        QueryWrapper<KnowPoint> queryWrapper = new QueryWrapper<KnowPoint>();
        if(StringUtils.isNotBlank(knowPoint.getCId()))
            queryWrapper.eq("c_id", knowPoint.getCId());
        if(StringUtils.isNotBlank(knowPoint.getTmId()))
            queryWrapper.eq("tm_id", knowPoint.getTmId());

        queryWrapper.eq("state", 1);
        List<KnowPoint> TermEntity = iKnowPointService.list(queryWrapper);
        return new ReturnData<List<KnowPoint>>().ok(TermEntity);
    }
    /*
    通过id，获取知识点信息
     */
    @Override
    public ReturnData<KnowPoint> getById(String id) {
        KnowPoint entity = iKnowPointService.getById(id);
        return new ReturnData<KnowPoint>().ok(entity);
    }

    @Override
    public ReturnData<KnowPoint> getDetailById(String id) {
        return null;
    }
}
