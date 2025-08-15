package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Article;
import com.hbsd._3dsy.st.entity.Notice;
import com.hbsd._3dsy.st.service.IArticleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器  文章管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/article")
@Api(tags = {"文章管理"})
public class ArticleController implements BaseController<Article> {

    @Autowired
    IArticleService iArticleService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询文章管理信息
     */
    @Override
    public ReturnData<IPage<Article>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Article> ipage = iArticleService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Article>>().ok(ipage);
    }

    /*
    添加文章管理信息
     */
    @Override
    public ReturnData<Object> add(Article entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iArticleService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑文章管理信息
     */
    @Override
    public ReturnData<Object> edit(Article entity, String accessToken) throws Exception {
        iArticleService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除文章管理信息
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iArticleService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }
    @GetMapping(value = "/getArticles")
    @ApiOperation(value = "获得推荐文章列表", notes = "获得推荐文章列表")
    public ReturnData<Object> getNotices() {
        QueryWrapper<Article> queryWrapper = new QueryWrapper<Article>();
        queryWrapper.eq("is_recom",1);
        queryWrapper.eq("state",1);
        queryWrapper.orderByDesc("create_time");
         List<Article> entity = iArticleService.list(queryWrapper);
        return new ReturnData<Object>().ok(entity);
    }
    /*
    通过id，获取文章管理信息
     */
    @Override
    public ReturnData<Article> getById(String id) {
        Article entity = iArticleService.getById(id);
        return new ReturnData<Article>().ok(entity);
    }

    @Override
    public ReturnData<Article> getDetailById(String id) {
        return null;
    }
}
