package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Chapter;
import com.hbsd._3dsy.st.entity.Procourses;
import com.hbsd._3dsy.st.entity.TeachMaterial;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.service.IChapterService;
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
 *  前端控制器   章节管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@Api(tags = {"章节管理"})
@RequestMapping("/st/chapter")
public class ChapterController implements BaseController<Chapter> {

    @Autowired
    IChapterService iChapterService;

    @Autowired
    SecurityUtil securityUtil;



    @GetMapping("/getList")
    @ApiOperation(value="列表多条件查询")
    public ReturnData<List<Chapter>> getList(@RequestParam(required = false) Map<String,String> searchVO,@RequestHeader String accessToken){
        List<Chapter> entity = iChapterService.getList(searchVO,accessToken);
        return new ReturnData<List<Chapter>>().ok(entity);
    }

    /*
    查询全部章节
     */
    @Override
    @LogRecord(name = "章节管理--查看分页", type = "")
    public ReturnData<IPage<Chapter>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Chapter> ipage = iChapterService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Chapter>>().ok(ipage);
    }

    /*
    添加章节
     */
    @Override
    @LogRecord(name = "章节管理--添加", type = "")
    public ReturnData<Object> add(Chapter entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iChapterService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑章节
     */
    @Override
    @LogRecord(name = "章节管理--修改", type = "")
    public ReturnData<Object> edit(Chapter entity, String accessToken) throws Exception {
        iChapterService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除章节
     */
    @Override
    @LogRecord(name = "章节管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iChapterService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id获取章节
     */
    @Override
    public ReturnData<Chapter> getById(String id) {
        Chapter entity = iChapterService.getById(id);
        return new ReturnData<Chapter>().ok(entity);
    }
    @PostMapping( "/getChapters")
    @ApiOperation(value = "查询章节列表")
    public ReturnData<List<Chapter>> getChapters(@RequestBody Chapter chapter) {
        QueryWrapper<Chapter> queryWrapper = new QueryWrapper<Chapter>();
        if(StringUtils.isNotBlank(chapter.getChapterPid()))
            queryWrapper.eq("chapter_pid", chapter.getChapterPid());
        if(StringUtils.isNotBlank(chapter.getTmId()))
            queryWrapper.eq("tm_id", chapter.getTmId());
        if(chapter.getChapterType()!=null)
            queryWrapper.eq("chapter_type", chapter.getChapterType());
        queryWrapper.eq("state", 1);
        List<Chapter> TermEntity = iChapterService.list(queryWrapper);
        return new ReturnData<List<Chapter>>().ok(TermEntity);
    }

    @Override
    public ReturnData<Chapter> getDetailById(String id) {
        return null;
    }


}
