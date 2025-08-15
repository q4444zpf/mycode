package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.ExperexercChildAnsw;
import com.hbsd._3dsy.st.service.IExperexercChildAnswService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;

/**
 * <p>
 *  答题消息前端控制器
 * </p>
 *
 * @author zpf
 * @since 2024-03-22
 */
@RestController
@RequestMapping("/st/experexerc-child-answer")
class ExperexercChildAnswController  implements BaseController<ExperexercChildAnsw> {
    
    @Autowired
    IExperexercChildAnswService experexercChildAnswerService;
    @Autowired
    SecurityUtil securityUtil;


    @Override
    public ReturnData<IPage<ExperexercChildAnsw>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) throws Exception {
        IPage<ExperexercChildAnsw> iPage = experexercChildAnswerService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<ExperexercChildAnsw>>().ok(iPage);
    }

    @Override
    @Transactional
    public ReturnData<Object> add(ExperexercChildAnsw entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());
        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        entity.setCreateTime(new Date());

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    @Override
    public ReturnData<Object> edit(ExperexercChildAnsw entity, String accessToken) throws Exception {
        return null;
    }

    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        return null;
    }

    @Override
    public ReturnData<ExperexercChildAnsw> getById(String id) {
        return null;
    }

    @Override
    public ReturnData<ExperexercChildAnsw> getDetailById(String id) {
        return null;
    }
}
