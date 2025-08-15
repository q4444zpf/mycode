package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.service.ITermService;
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
 *  前端控制器   学期信息管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/term")
@Api(tags = {"学期信息管理"})
public class TermController implements BaseController<Term> {
    @Autowired
    ITermService iTermService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询学期全部信息 *
     */
    @Override
    public ReturnData<IPage<Term>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Term> ipage = iTermService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Term>>().ok(ipage);
    }

    /*
    添加学期信息  *
     */
    @Override
    public ReturnData<Object> add(Term entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iTermService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑学期信息 *
     */
    @Override
    public ReturnData<Object> edit(Term entity, String accessToken) throws Exception {
        iTermService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    根据id批量删除学期信息 *
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iTermService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id获取学期信息 *
     */
    @Override
    public ReturnData<Term> getById(String id) {
        Term entity = iTermService.getById(id);
        return new ReturnData<Term>().ok(entity);
    }

    @GetMapping( "/getTerms")
    @ApiOperation(value = "查询学期列表")
    public ReturnData<List<Term>> getTerms() {
        List<Term> TermEntity = iTermService.list();
        return new ReturnData<List<Term>>().ok(TermEntity);
    }
    /*
    通过关联id获取学期信息
     */
    @Override
    public ReturnData<Term> getDetailById(String id) {

        return null;
    }


}
