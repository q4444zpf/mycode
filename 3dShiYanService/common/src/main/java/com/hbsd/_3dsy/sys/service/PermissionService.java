package com.hbsd._3dsy.sys.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.sys.entity.Permission;

import java.util.List;

/**
 * 权限接口
 * @author Exrick
 */
public interface PermissionService extends IService<Permission> {

    List<Permission> findAllOrderBySortOrder();

    /**
     * 通过层级查找
     * 默认升序
     * @param level
     * @return
     */
    List<Permission> findByLevelOrderBySortOrder(Integer level);

    /**
     * 通过parendId查找
     * @param parentId
     * @return
     */
    List<Permission> findByParentIdOrderBySortOrder(String parentId);

    /**
     * 通过类型和状态获取
     * @param type
     * @param status
     * @return
     */
    List<Permission> findByTypeAndStatusOrderBySortOrder(Integer type, Integer status);

    /**
     * 通过名称获取
     * @param title
     * @return
     */
    List<Permission> findByTitle(String title);

    /**
     * 模糊搜索
     * @param title
     * @return
     */
    List<Permission> findByTitleLikeOrderBySortOrder(String title);

    /**
     * 查询所有菜单项目
     *
     * @return
     */
    List<Permission> findAll();

    /**
     * 通过用户id获取
     * @param userId
     * @return
     */
    List<Permission> findByUserId(String userId);

    /**
     * 通过用户id和页面路径path获取按钮权限
     *
     * @param userId
     * @param path
     * @return
     */
    List<Permission> findButtonByUserId(String userId, String path);


    List<Permission> findByParth(String path);
}