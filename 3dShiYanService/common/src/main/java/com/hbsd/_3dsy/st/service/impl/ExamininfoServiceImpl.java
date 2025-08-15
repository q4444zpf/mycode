package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Curriculum;
import com.hbsd._3dsy.st.entity.Examininfo;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.mapper.CurriculumMapper;
import com.hbsd._3dsy.st.mapper.ExamininfoMapper;
import com.hbsd._3dsy.st.service.IExamininfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Map;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@Service
public class ExamininfoServiceImpl extends ServiceImpl<ExamininfoMapper, Examininfo> implements IExamininfoService {

    @Resource
    ExamininfoMapper examininfoMapper;

    @Override
    public IPage<Examininfo> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //分页器对象
        IPage<Examininfo> page = new Page<Examininfo>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Examininfo> queryWrapper = new QueryWrapper<Examininfo>();

        // 当前用户所属机构ID
        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("tp.tp_name", searchVo.get("name"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgId"))) {
            queryWrapper.eq("t.org_id", searchVo.get("orgId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgYuanId"))) {
            queryWrapper.eq("t.org_yuan_id", searchVo.get("orgYuanId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgXiId"))) {
            queryWrapper.eq("t.org_xi_id", searchVo.get("orgXiId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("classId"))) {
            queryWrapper.eq("t.class_id", searchVo.get("classId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("termId"))) {
            queryWrapper.eq("t.term_id", searchVo.get("termId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("currId"))) {
            queryWrapper.eq("tp.curr_id", searchVo.get("currId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("stuId"))) {
            queryWrapper.eq("t.stu_id", searchVo.get("stuId"));
        }

        //发布时间
        if (StrUtil.isNotBlank(searchVo.get("startDate")) && StrUtil.isNotBlank(searchVo.get("endDate"))) {
            Date start = DateUtil.parse(searchVo.get("startDate"));
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.between("t.create_time", start, DateUtil.endOfDay(end));
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date start = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.gt("t.create_time", start);
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.lt("t.create_time", end);
        }

        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);
        //通过创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        //分页查询课程信息
        IPage<Examininfo> athleteBOIPage = null;
        try {
            athleteBOIPage = examininfoMapper.findPage(page, queryWrapper);
        } catch (Exception e) {

        }

        return athleteBOIPage;
    }

    @Override
    public IPage<Examininfo> FenXin(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //分页器对象
        IPage<Examininfo> page = new Page<Examininfo>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Examininfo> queryWrapper = new QueryWrapper<Examininfo>();
        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("s.realname", searchVo.get("name"));
        }

        if (StrUtil.isNotBlank(searchVo.get("orgId"))) {
            queryWrapper.eq("s.pro_id", searchVo.get("orgId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgYuanId"))) {
            queryWrapper.eq("s.org_yuan_id", searchVo.get("orgYuanId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgXiId"))) {
            queryWrapper.eq("s.org_xi_id", searchVo.get("orgXiId"));
        }

        if (StrUtil.isNotBlank(searchVo.get("stuId"))) {
            queryWrapper.eq("t.stu_id", searchVo.get("stuId"));
        }



        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);


        //分页查询课程信息
        IPage<Examininfo> athleteBOIPage = null;
        try {
            athleteBOIPage = examininfoMapper.FenXin(page, queryWrapper);
        } catch (Exception e) {

        }

        return athleteBOIPage;
    }

//    @Override
//    public Map<String, String> getAnalysis() {
//        return examininfoMapper.getAnalysis();
//    }

}
