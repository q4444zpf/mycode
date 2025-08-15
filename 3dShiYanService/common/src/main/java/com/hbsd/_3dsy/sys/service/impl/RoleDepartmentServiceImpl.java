package com.hbsd._3dsy.sys.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.sys.entity.RoleDepartment;
import com.hbsd._3dsy.sys.mapper.RoleDepartmentMapper;
import com.hbsd._3dsy.sys.service.RoleDepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 角色部门接口实现
 * @author Exrick
 */
@Slf4j
@Service
@Transactional
public class RoleDepartmentServiceImpl extends ServiceImpl<RoleDepartmentMapper, RoleDepartment> implements RoleDepartmentService {

    @Autowired
    private RoleDepartmentMapper roleDepartmentMapper;

    @Override
    public List<RoleDepartment> findByRoleId(String roleId) {
//        return roleDepartmentDao.findByRoleId(roleId);
        return roleDepartmentMapper.selectList(new QueryWrapper<RoleDepartment>().eq("role_id", roleId));
    }

    @Override
    public void deleteByRoleId(String roleId) {

//        roleDepartmentDao.deleteByRoleId(roleId);
        roleDepartmentMapper.delete(new QueryWrapper<RoleDepartment>().eq("role_id", roleId));
    }

    @Override
    public void deleteByDepartmentId(String departmentId) {
//        roleDepartmentDao.deleteByDepartmentId(departmentId);
        roleDepartmentMapper.delete(new QueryWrapper<RoleDepartment>().eq("department_id", departmentId));
    }
}