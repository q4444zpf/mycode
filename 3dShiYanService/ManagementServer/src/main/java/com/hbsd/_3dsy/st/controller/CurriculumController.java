package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Curriculum;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.service.ICurriculumService;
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
 *  前端控制器  课程管理
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/curriculum")
@Api(tags = {"课程管理"})
public class CurriculumController implements BaseController<Curriculum> {

    @Autowired
    ICurriculumService iCurriculumService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询全部课程信息
     */
    @Override
    @LogRecord(name = "课程管理--查看分页", type = "")
    public ReturnData<IPage<Curriculum>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<Curriculum> ipage = iCurriculumService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<Curriculum>>().ok(ipage);
    }

    /*
    添加课程信息
     */
    @Override
    @LogRecord(name = "课程管理--添加", type = "")
    public ReturnData<Object> add(Curriculum entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }

        //保存
        iCurriculumService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑课程信息
     */
    @Override
    @LogRecord(name = "课程管理--修改", type = "")
    public ReturnData<Object> edit(Curriculum entity, String accessToken) throws Exception {
        iCurriculumService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除课程信息
     */
    @Override
    @LogRecord(name = "课程管理--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iCurriculumService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id获取课程信息
     */
    @Override
    public ReturnData<Curriculum> getById(String id) {
        Curriculum entity = iCurriculumService.getById(id);
        return new ReturnData<Curriculum>().ok(entity);
    }
    @GetMapping( "/getCurriculums")
    @ApiOperation(value = "查询课程列表")
    public ReturnData<List<Curriculum>> getCurriculums() {
        List<Curriculum> curriculumList = iCurriculumService.list();
        return new ReturnData<List<Curriculum>>().ok(curriculumList);
    }

    @Override
    public ReturnData<Curriculum> getDetailById(String id) {
        return null;
    }
}
