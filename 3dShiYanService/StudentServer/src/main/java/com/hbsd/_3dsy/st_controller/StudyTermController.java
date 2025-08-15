package com.hbsd._3dsy.st_controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.StudyTerm;
import com.hbsd._3dsy.st.entity.TheoryStudy;
import com.hbsd._3dsy.st.service.IStudyTermService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;

/**
 * <p>
 *  前端控制器  学生选课信息
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@RestController
@RequestMapping("/st/study-term")
@Api(tags = {"学生选课"})
public class StudyTermController implements BaseController<StudyTerm> {

    @Autowired
    IStudyTermService iStudyTermService;

    @Autowired
    SecurityUtil securityUtil;

    /*
    查询学生选课信息
     */
    @Override
    public ReturnData<IPage<StudyTerm>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<StudyTerm> ipage = iStudyTermService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<StudyTerm>>().ok(ipage);
    }

    /*
    添加学生选课信息
     */
    @Override
    public ReturnData<Object> add(StudyTerm entity, String accessToken) {
        //添加创建时间
        entity.setCreateTime(new Date());

        //添加创建人
        if(securityUtil.getCurrUser()!=null){
            String currentUserId = securityUtil.getCurrUser().getId();
            entity.setCreateUser(currentUserId);
        }
        QueryWrapper<StudyTerm> studyQueryWrapper=new QueryWrapper<StudyTerm>();
        studyQueryWrapper.eq("stu_id",entity.getStuId());
        studyQueryWrapper.eq("curr_id",entity.getCurrId());
        studyQueryWrapper.eq("class_id",entity.getClassId());
        studyQueryWrapper.eq("term_id",entity.getTermId());
        studyQueryWrapper.eq("state",1);
        studyQueryWrapper.eq("deleted",0);
        iStudyTermService.remove(studyQueryWrapper);

        //保存
        iStudyTermService.save(entity);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    /*
    编辑学生选课信息
     */
    @Override
    public ReturnData<Object> edit(StudyTerm entity, String accessToken) throws Exception {
        iStudyTermService.updateById(entity);
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /*
    通过多个id，批量删除学生选择信息
     */
    @Override
    public ReturnData<Object> delByIds(String[] ids) {
        for(String id : ids){
            iStudyTermService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("删除成功");
    }

    /*
    通过id，获取选择选课信息
     */
    @Override
    public ReturnData<StudyTerm> getById(String id) {
        return null;
    }

    @Override
    public ReturnData<StudyTerm> getDetailById(String id) {
        return null;
    }
}
