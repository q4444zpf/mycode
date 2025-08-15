package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.entity.Organization;
import com.hbsd._3dsy.st.entity.Student;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.mapper.StudentMapper;
import com.hbsd._3dsy.st.service.IStudentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 学生信息表 服务实现类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements IStudentService {

    @Resource
    StudentMapper studentMapper;

    @Override
    public IPage<Student> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Student> page = new Page<Student>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());
        //条件构造器对象
        QueryWrapper<Student> queryWrapper = new QueryWrapper<Student>();
        if (StrUtil.isNotBlank(searchVo.get("state"))) {
            queryWrapper.eq("t.state", searchVo.get("state"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgYuanId"))) {
            queryWrapper.eq("t.org_yuan_id", searchVo.get("orgYuanId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgXiId"))) {
            queryWrapper.eq("t.org_xi_id", searchVo.get("orgXiId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgId"))) {
            queryWrapper.eq("t.org_id", searchVo.get("orgId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("t.realname", searchVo.get("name"));
        }
        if (StrUtil.isNotBlank(searchVo.get("unitName"))) {
            queryWrapper.like("t.unit_name", searchVo.get("unitName"));
        }
        if (StrUtil.isNotBlank(searchVo.get("phone"))) {
            queryWrapper.like("t.phone", searchVo.get("phone"));
        }

        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);

        //4、根据创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        //5、分页查询学生信息
        IPage<Student> athleteBOIPage = null;
        try {
            athleteBOIPage = studentMapper.findPage(page, queryWrapper);
        } catch (Exception e) {

        }

        return athleteBOIPage;
    }

    public Student getStudentByUserName(String username) {
        QueryWrapper<Student> queryWrapper = new QueryWrapper<>();
        queryWrapper.nested(qw -> qw.eq("username", username).or().eq("phone", username));
        queryWrapper.eq("state", 1);
        return studentMapper.selectOne(queryWrapper);
    }
}
