package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.TheoryStudy;
import com.hbsd._3dsy.st.service.ITheoryStudyService;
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
@RequestMapping("/st/theory-study")
@Api(tags = {"理伦学习"})
public class TheoryStudyController implements BaseController<TheoryStudy> {
    @Autowired
    ITheoryStudyService iTheoryStudyService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询理论管理全部信息
     */
    @Override
    public ReturnData<IPage<TheoryStudy>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<TheoryStudy> ipage = iTheoryStudyService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<TheoryStudy>>().ok(ipage);
    }

    /*
    添加理论管理信息
     */
    @Override
    public ReturnData<Object> add(TheoryStudy entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        QueryWrapper<TheoryStudy> studyQueryWrapper=new QueryWrapper<TheoryStudy>();
        studyQueryWrapper.eq("stu_id",entity.getStuId());
        studyQueryWrapper.eq("theory_id",entity.getTheoryId());
        studyQueryWrapper.eq("class_id",entity.getClassId());
        studyQueryWrapper.eq("term_id",entity.getTermId());
        studyQueryWrapper.eq("state",1);
        studyQueryWrapper.eq("deleted",0);
        iTheoryStudyService.remove(studyQueryWrapper);

        //保存
        iTheoryStudyService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑理论管理信息
     */
    @Override
    public ReturnData<Object> edit(TheoryStudy entity, String accessToken) throws Exception {
        iTheoryStudyService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除理论管理
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iTheoryStudyService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id获取理论管理信息
     */
    @Override
    public ReturnData<TheoryStudy> getById(String id) {
        TheoryStudy entity = iTheoryStudyService.getById(id);
        return new ReturnData<TheoryStudy>().ok(entity);
    }

    @Override
    public ReturnData<TheoryStudy> getDetailById(String id) {
        return null;
    }

}
