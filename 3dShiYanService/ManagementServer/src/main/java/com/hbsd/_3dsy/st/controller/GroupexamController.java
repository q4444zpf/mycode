package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Experiment;
import com.hbsd._3dsy.st.entity.Groupexam;
import com.hbsd._3dsy.st.service.IExperimentService;
import com.hbsd._3dsy.st.service.IGroupexamService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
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
@Api(tags = {"组考"})
@RequestMapping("/st/groupexam")
public class GroupexamController implements BaseController<Groupexam> {
    @Autowired
    IGroupexamService iGroupexamService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询实验管理信息
     */
    @Override
    @LogRecord(name = "组考--查看分页", type = "")
    public ReturnData<IPage<Groupexam>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Groupexam> ipage = iGroupexamService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Groupexam>>().ok(ipage);
    }

    /*
    添加实验管理信息
     */
    @Override
    @LogRecord(name = "组考--添加", type = "")
    public ReturnData<Object> add(Groupexam entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iGroupexamService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑实验管理信息
     */
    @Override
    @LogRecord(name = "组考--修改", type = "")
    public ReturnData<Object> edit(Groupexam entity, String accessToken) throws Exception {
        iGroupexamService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除实验管理信息
     */
    @Override
    @LogRecord(name = "组考--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iGroupexamService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取实验管理信息
     */
    @Override
    public ReturnData<Groupexam> getById(String id) {
        Groupexam entity = iGroupexamService.getById(id);
        return new ReturnData<Groupexam>().ok(entity);
    }

    @Override
    public ReturnData<Groupexam> getDetailById(String id) {
        return null;
    }

}
