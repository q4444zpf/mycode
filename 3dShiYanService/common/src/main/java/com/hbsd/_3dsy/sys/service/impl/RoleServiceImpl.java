package com.hbsd._3dsy.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.sys.entity.Role;
import com.hbsd._3dsy.sys.mapper.RoleMapper;
import com.hbsd._3dsy.sys.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 角色接口实现
 *
 * @author Exrickx
 */
@Slf4j
@Service
@Transactional
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public List<Role> findByDefaultRole(Boolean defaultRole) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("default_role", defaultRole);
        return roleMapper.selectList(queryWrapper);
    }

    @Override
    public IPage<Role> findAll(Pageable pageable) {
        //分页器对象
        IPage<Role> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<Role>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());
        return roleMapper.selectPage(page, null);
    }

    @Override
    public Role getIdByName(String name) {
        return roleMapper.getIdByName(name);
    }
    @Override
    public List<Role> getListByType(String type) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        if (type.equals("-1")) {
            queryWrapper.ne("data_type", "3");
        }
        if (type.equals("-2")) {
            queryWrapper.ne("data_type", "1");
        }
        return roleMapper.selectList(queryWrapper);
    }

}
