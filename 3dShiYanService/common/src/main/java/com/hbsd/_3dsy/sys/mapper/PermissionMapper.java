package com.hbsd._3dsy.sys.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbsd._3dsy.sys.entity.Permission;
import com.hbsd._3dsy.sys.entity.RolePermission;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author Exrickx
 */

public interface PermissionMapper extends BaseMapper<Permission> {

    /**
     * 查询所有菜单项目
     *
     * @return
     */
    List<Permission> findAll1();

    /**
     * 通过用户id获取
     *
     * @param userId
     * @return
     */
    List<Permission> findByUserId(@Param("userId") String userId);

    /**
     * 通过用户id和页面路径path获取按钮权限
     *
     * @param userId
     * @param path
     * @return
     */
    List<Permission> findButtonByUserId(@Param("userId") String userId, @Param("path") String path);

    List<Permission> findByParth(@Param("path") String path);


    /**
     * 根据角色id，删除角色所有权限
     *
     * @param roleId
     */
    Integer deletePermissionByroleId(@Param("roleId") String roleId);

    /**
     * 插入权限角色
     * @param list
     * @return
     */
    Integer insertRolePermission(List<RolePermission> list);
}
