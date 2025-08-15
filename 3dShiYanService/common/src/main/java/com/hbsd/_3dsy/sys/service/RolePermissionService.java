package com.hbsd._3dsy.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.sys.entity.RolePermission;

import java.util.List;

/**
 * 角色权限接口
 * @author Exrick
 */
public interface RolePermissionService extends IService<RolePermission> {

    /**
     * 保存权限
     * @param roleId 角色ID
     * @param permIds 权限id列表
     */
    void saveAll(String roleId, String[] permIds);

    /**
     * 通过permissionId获取
     * @param permissionId
     * @return
     */
    List<RolePermission> findByPermissionId(String permissionId);

    /**
     * 通过roleId获取
     * @param roleId
     * @return
     */
    List<RolePermission> findByRoleId(String roleId);

    /**
     * 通过roleId删除
     * @param roleId
     */
    void deleteByRoleId(String roleId);
}