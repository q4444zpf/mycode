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
import com.hbsd._3dsy.st.entity.Comment;
import com.hbsd._3dsy.st.entity.Groupexam;
import com.hbsd._3dsy.st.entity.Interaction;
import com.hbsd._3dsy.st.service.ICommentService;
import com.hbsd._3dsy.st.service.impl.InteractionServiceImpl;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
@Api(tags = {"互动"})
@RequestMapping("/st/interaction")
public class InteractionController implements BaseController<Interaction> {
    @Autowired
    InteractionServiceImpl interactionService;

    @Autowired
    SecurityUtil securityUtil;
    /*
    查询全部年级信息
     */
    @Override
    @LogRecord(name = "互动--查看分页", type = "")
    public ReturnData<IPage<Interaction>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Interaction> ipage = interactionService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Interaction>>().ok(ipage);

    }

    /*
    添加年级信息
     */
    @Override
    @LogRecord(name = "互动--添加", type = "")
    public ReturnData<Object> add(Interaction entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        interactionService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑年级信息
     */
    @Override
    @LogRecord(name = "互动--修改", type = "")
    public ReturnData<Object> edit(Interaction entity, String accessToken) throws Exception {
        interactionService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除年级信息
     */
    @Override
    @LogRecord(name = "互动--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            interactionService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id查询年级信息
     */
    @Override
    public ReturnData<Interaction> getById(String id) {
        Interaction entity = interactionService.getById(id);
        return new ReturnData<Interaction>().ok(entity);
    }
    @GetMapping( "/getInteractions")
    @ApiOperation(value = "查询互动列表")
    public ReturnData<List<Interaction>> getComments(@RequestParam String id) {
        QueryWrapper<Interaction> queryWrapper = new QueryWrapper<Interaction>();
        queryWrapper.eq("sourse_id", id);
        queryWrapper.orderByDesc("create_time");
        queryWrapper.eq("state", 1);
        List<Interaction> TermEntity = interactionService.list(queryWrapper);
        return new ReturnData<List<Interaction>>().ok(TermEntity);
    }

    @Override
    public ReturnData<Interaction> getDetailById(String id) {
        return null;
    }

}
