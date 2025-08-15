package com.hbsd._3dsy.st.controller;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.BaseController;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.StudyTerm;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.service.IStudentService;
import com.hbsd._3dsy.st.service.IStudyTermService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @LogRecord(name = "学生选课信息--查看分页", type = "")
    public ReturnData<IPage<StudyTerm>> getPage(Map<String, String> searchVo, PageVo pageVo, String accessToken) {
        IPage<StudyTerm> ipage = iStudyTermService.findPage(searchVo, PageUtil.initPage(pageVo),accessToken);
        return new ReturnData<IPage<StudyTerm>>().ok(ipage);
    }

    /*
    添加学生选课信息
     */
    @Override
    @LogRecord(name = "学生选课信息--添加", type = "")
    public ReturnData<Object> add(StudyTerm entity, String accessToken) {
        return null;
    }

    /*
    编辑学生选课信息
     */
    @Override
    @LogRecord(name = "学生选课信息--修改", type = "")
    public ReturnData<Object> edit(StudyTerm entity, String accessToken) throws Exception {
        return null;
    }

    /*
    通过多个id，批量删除学生选择信息
     */
    @Override
    @LogRecord(name = "学生选课信息--删除单个", type = "")
    public ReturnData<Object> delByIds(String[] ids) {
        return null;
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
