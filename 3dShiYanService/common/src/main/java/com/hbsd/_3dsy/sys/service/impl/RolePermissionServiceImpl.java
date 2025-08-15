package com.hbsd._3dsy.sys.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.sys.entity.RolePermission;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.mapper.PermissionMapper;
import com.hbsd._3dsy.sys.mapper.RolePermissionMapper;
import com.hbsd._3dsy.sys.service.RolePermissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 角色权限接口实现
 *
 * @author Exrick
 */
@Slf4j
@Service
public class RolePermissionServiceImpl extends ServiceImpl<RolePermissionMapper, RolePermission> implements RolePermissionService {

    @Autowired
    private RolePermissionMapper rolePermissionMapper;


    @Resource
    private PermissionMapper permissionMapper;

    @Autowired
    private SecurityUtil securityUtil;

    @Override
    public List<RolePermission> findByPermissionId(String permissionId) {

        return rolePermissionMapper.selectList(new QueryWrapper<RolePermission>().eq("permission_id", permissionId));
    }

    @Override
    public List<RolePermission> findByRoleId(String roleId) {

        return rolePermissionMapper.selectList(new QueryWrapper<RolePermission>().eq("role_id", roleId));
    }

    @Override
    public void deleteByRoleId(String roleId) {

        rolePermissionMapper.deleteById(roleId);
    }

    /**
     * 保存权限
     *
     * @param roleId  角色ID
     * @param permIds 权限id列表
     */
    @Override
    public void saveAll(String roleId, String[] permIds) {

        User user = securityUtil.getCurrUser();

        // 删除原有权限
        permissionMapper.deletePermissionByroleId(roleId);

        // 批量插入，50行为一批次
        Integer count = permIds.length / 50;
        if (permIds.length % 50 > 0) {
            count = count + 1;
        }

        //分配新权限 为保障一次插入数据不能超大，所以一批次直插入50条
        for (int i = 0; i < count; i++) {
            List<RolePermission> rp_list = new ArrayList<>();
            for (int j = 0; j < 50; j++) {
                Integer index = i * 50 + j;
                if (index < permIds.length) {
                    RolePermission rolePermission = new RolePermission();
                    rolePermission.setRoleId(roleId);
                    rolePermission.setPermissionId(permIds[index]);
                    rolePermission.setCreateUser(user.getId());
                    rolePermission.setCreateTime(new Date());
                    rp_list.add(rolePermission);
                } else {
                    break;
                }
            }
            permissionMapper.insertRolePermission(rp_list);
        }

    }
}