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
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.entity.Comment;
import com.hbsd._3dsy.st.service.IClassService;
import com.hbsd._3dsy.st.service.ICommentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections.map.HashedMap;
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
@RequestMapping("/st/comment")
@Api(tags = {"st_comment"})
public class CommentController implements BaseController<Comment> {

    @Autowired
    ICommentService iCommentService;

    @Autowired
    SecurityUtil securityUtil;
    /*
    查询全部年级信息
     */
    @Override
    @LogRecord(name = "st_comment--查看分页", type = "")
    public ReturnData<IPage<Comment>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Comment> ipage = iCommentService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        ipage.getRecords().forEach(o->{
            Map<String, String> searchVo1=new HashedMap();
            searchVo1.put("comId",o.getId());
            o.setCommentList(iCommentService.getList(searchVo1,accessToken));
        });
        return new ReturnData<IPage<Comment>>().ok(ipage);
    }

    /*
    添加年级信息
     */
    @Override
    @LogRecord(name = "st_comment--添加", type = "")
    public ReturnData<Object> add(Comment entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        iCommentService.save(entity);
        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑年级信息
     */
    @Override
    @LogRecord(name = "st_comment--修改", type = "")
    public ReturnData<Object> edit(Comment entity, String accessToken) throws Exception {
        iCommentService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除年级信息
     */
    @Override
    @LogRecord(name = "st_comment--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iCommentService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id查询年级信息
     */
    @Override
    public ReturnData<Comment> getById(String id) {
        Comment entity = iCommentService.getById(id);
        return new ReturnData<Comment>().ok(entity);
    }
    @GetMapping( "/getComments")
    @ApiOperation(value = "查询评论列表")
    public ReturnData<List<Comment>> getComments(@RequestParam String id) {
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<Comment>();
         queryWrapper.eq("sourse_id", id);
        queryWrapper.orderByDesc("create_time");
        queryWrapper.eq("state", 1);
        List<Comment> TermEntity = iCommentService.list(queryWrapper);
        return new ReturnData<List<Comment>>().ok(TermEntity);
    }

    @Override
    public ReturnData<Comment> getDetailById(String id) {
        return null;
    }

}
