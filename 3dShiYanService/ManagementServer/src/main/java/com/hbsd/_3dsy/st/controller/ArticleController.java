package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Article;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.service.IArticleService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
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
    @LogRecord(name = "文章管理--查看分页", type = "")
    public ReturnData<IPage<Article>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Article> ipage = iArticleService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Article>>().ok(ipage);
    }

    /*
    添加文章管理信息
     */
    @Override
    @LogRecord(name = "文章管理--添加", type = "")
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
    @LogRecord(name = "文章管理--修改", type = "")
    public ReturnData<Object> edit(Article entity, String accessToken) throws Exception {
        iArticleService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除文章管理信息
     */
    @Override
    @LogRecord(name = "文章管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iArticleService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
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
