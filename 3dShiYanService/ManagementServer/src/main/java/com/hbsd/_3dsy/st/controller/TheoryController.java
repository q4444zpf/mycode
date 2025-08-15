package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.entity.Theory;
import com.hbsd._3dsy.st.service.ITheoryService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;

/**
 * <p>
 *  前端控制器   理论管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/theory")
@Api(tags = {"理论表"})
public class TheoryController implements BaseController<Theory> {

    @Autowired
    ITheoryService iTheoryService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询理论管理全部信息
     */
    @Override
    @LogRecord(name = "理论管理--查看分页", type = "")
    public ReturnData<IPage<Theory>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Theory> ipage = iTheoryService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Theory>>().ok(ipage);
    }

    /*
    添加理论管理信息
     */
    @Override
    @LogRecord(name = "理论管理--添加", type = "")
    public ReturnData<Object> add(Theory entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iTheoryService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑理论管理信息
     */
    @Override
    @LogRecord(name = "理论管理--修改", type = "")
    public ReturnData<Object> edit(Theory entity, String accessToken) throws Exception {
        iTheoryService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除理论管理
     */
    @Override
    @LogRecord(name = "理论管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iTheoryService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id获取理论管理信息
     */
    @Override
    public ReturnData<Theory> getById(String id) {
        Theory entity = iTheoryService.getById(id);
        return new ReturnData<Theory>().ok(entity);
    }

    @Override
    public ReturnData<Theory> getDetailById(String id) {
        return null;
    }
}
