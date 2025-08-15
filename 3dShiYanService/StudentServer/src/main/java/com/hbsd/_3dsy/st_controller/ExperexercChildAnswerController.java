package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Experexerc;
import com.hbsd._3dsy.st.entity.ExperexercChildAnsw;
import com.hbsd._3dsy.st.service.IExperexercChildAnswService;
import com.hbsd._3dsy.st.service.IExperexercChildService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zpf
 * @since 2024-03-22
 */
@RestController
@RequestMapping("/st/experexercchildanswer")
public class ExperexercChildAnswerController implements BaseController<ExperexercChildAnsw> {
    @Autowired
    IExperexercChildAnswService iExperexercChildAnswService;
    @Override
    public ReturnData<IPage<ExperexercChildAnsw>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) throws Exception {
        IPage<ExperexercChildAnsw> ipage = iExperexercChildAnswService.findPage(searchVo, PageUtil.initPage(pageVo), accessToken);
        return new ReturnData<IPage<ExperexercChildAnsw>>().ok(ipage);
    }

    @Override
    public ReturnData<Object> add(@Valid ExperexercChildAnsw entity, String accessToken) {
        return null;
    }

    @Override
    public ReturnData<Object> edit(@Valid ExperexercChildAnsw entity, String accessToken) throws Exception {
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
