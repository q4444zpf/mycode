package com.hbsd._3dsy.sys.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.common.constant.CommonConstant;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.entity.UserRole;
import com.hbsd._3dsy.sys.mapper.UserMapper;
import com.hbsd._3dsy.sys.mapper.UserRoleMapper;
import com.hbsd._3dsy.sys.service.UserRoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 用户角色接口实现
 *
 * @author Exrickx
 */
@Slf4j
@Service
@Transactional
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements UserRoleService {

    @Autowired
    private UserRoleMapper userRoleMapper;

    private UserMapper userMapper;


    @Override
    public List<UserRole> findByRoleId(String roleId) {
        QueryWrapper<UserRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role_id", roleId);
        return userRoleMapper.selectList(queryWrapper);
    }

    @Override
    public List<User> findUserByRoleId(String roleId) {
        QueryWrapper<UserRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role_id", roleId);
        List<UserRole> userRoleList = userRoleMapper.selectList(queryWrapper);
        List<User> list = new ArrayList<>();
        for (UserRole ur : userRoleList) {
            User u = userMapper.selectById(ur.getUserId());
            if (u != null && CommonConstant.USER_STATUS_NORMAL.equals(u.getStatus())) {
                list.add(u);
            }
        }
        return list;
    }

    @Override
    public void deleteByUserId(String userId) {
        userRoleMapper.deleteUserRolelByUid(userId);
    }
}
