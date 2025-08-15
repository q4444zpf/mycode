package com.hbsd._3dsy.st_controller;


import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Comment;
import com.hbsd._3dsy.st.entity.Student;
import com.hbsd._3dsy.st.service.ICommentService;
import com.hbsd._3dsy.st.service.IStudentService;
import com.hbsd._3dsy.st.service.IStudyTermService;
import com.hbsd._3dsy.st.vo.CommentVo;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.service.mybatis.IUserService;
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
@Api(tags = {"评价"})
public class CommentController implements BaseController<Comment> {

    @Autowired
    ICommentService iCommentService;
    @Autowired
    IStudentService iStudentService;
    @Autowired
    IUserService iUserService;

    @Autowired
    SecurityUtil securityUtil;
    /*
    查询全部年级信息
     */
    @Override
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
    public ReturnData<Object> edit(Comment entity, String accessToken) throws Exception {
        iCommentService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除年级信息
     */
    @Override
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
    @PostMapping( "/getComments")
    @ApiOperation(value = "查询评论列表")
    public ReturnData<List<Comment>> getComments(@RequestBody Comment comment) {
        QueryWrapper<Comment> queryWrapper = new QueryWrapper<Comment>();
        if(StringUtils.isNotBlank(comment.getCreateUser())){
            queryWrapper.eq("create_user", comment.getCreateUser());
        }
        if(StringUtils.isNotBlank(comment.getSourseId())){
            queryWrapper.eq("Sourse_id", comment.getSourseId());
        }
        queryWrapper.eq("com_type", 1);
        queryWrapper.eq("state", 1);
        queryWrapper.eq("deleted", 0);
        queryWrapper.orderByDesc("create_time");

        List<Comment> TermEntity = iCommentService.list(queryWrapper);

        TermEntity.forEach(o->{
            Student student=iStudentService.getById(o.getCreateUser());
            o.setRealname(student.getRealname());
            QueryWrapper<Comment> queryWrapper1= new QueryWrapper<Comment>();
            queryWrapper1.eq("com_id",o.getCreateUser());
            o.setCommentList(iCommentService.list(queryWrapper1));
            o.getCommentList().forEach(e->{
                User user=iUserService.getById(e.getCreateUser());
                e.setRealname(user.getName());
            });
        });
        return new ReturnData<List<Comment>>().ok(TermEntity);
    }
    @PostMapping( "/SaveComments")
    @ApiOperation(value = "保存评论")
    public ReturnData SaveComments(@RequestParam String commentVo) {
        String ss=String.valueOf(JSON.parse(commentVo));
        CommentVo info = JSON.parseObject(ss, CommentVo.class);
        Comment comment=new Comment();
        comment.setCreateUser(info.getUserId());
        comment.setCreateTime(new Date());
        comment.setState(1);
        comment.setSourseType(2);
        comment.setSourseId(info.getExamId());
        comment.setContern(info.getAdvise());
        comment.setComType(1);
        return new ReturnData().ok("评论成功");
    }

    @Override
    public ReturnData<Comment> getDetailById(String id) {
        return null;
    }

}
