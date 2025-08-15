package com.hbsd._3dsy.sys.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.sys.entity.Permission;
import com.hbsd._3dsy.sys.mapper.PermissionMapper;
import com.hbsd._3dsy.sys.service.PermissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 权限接口实现
 * @author Exrick
 */
@Slf4j
@Service
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission> implements PermissionService {

    @Resource
    private PermissionMapper permissionMapper;

    /**
     * 查询所有菜单项目
     *
     * @return
     */
    @Override
    public List<Permission> findAll() {
        return permissionMapper.findAll1();
    }

    @Override
    public List<Permission> findByUserId(String userId) {
        return permissionMapper.findByUserId(userId);
    }

    /**
     * 通过用户id和页面路径path获取按钮权限
     *
     * @param userId
     * @param path
     * @return
     */
    @Override
    @DS("sysdb")
    public List<Permission> findButtonByUserId(String userId, String path) {
        return permissionMapper.findButtonByUserId(userId, path);
    }

    @Override
    public List<Permission> findByParth(String path) {
        return permissionMapper.findByParth(path);
    }

//    public List<Permission> findAll(){
////        QueryWrapper<Permission>  queryWrapper=new QueryWrapper<>();
//        return permissionMapper.selectList(null);
//    }

    @Override
    public List<Permission> findAllOrderBySortOrder() {
//        Sort order = new Sort(Sort.Direction.ASC, "sortOrder");
        QueryWrapper<Permission> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByAsc("sort_order");
        return permissionMapper.selectList(queryWrapper);
    }

    @Override
    public List<Permission> findByLevelOrderBySortOrder(Integer level) {
//        return permissionMapper.findByLevelOrderBySortOrder(level);
        QueryWrapper<Permission> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("level", level).orderByAsc("sort_order");
        return permissionMapper.selectList(queryWrapper);
    }

    @Override
    public List<Permission> findByParentIdOrderBySortOrder(String parentId) {
//        return permissionMapper.findByParentIdOrderBySortOrder(parentId);
        QueryWrapper<Permission> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("Parent_Id", parentId).orderByAsc("sort_order");
        return permissionMapper.selectList(queryWrapper);
    }

    @Override
    public List<Permission> findByTypeAndStatusOrderBySortOrder(Integer type, Integer status) {
        QueryWrapper<Permission> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type", type).eq("status", status).orderByAsc("sort_order");
        return permissionMapper.selectList(queryWrapper);
    }

    @Override
    public List<Permission> findByTitle(String title) {

//        return permissionMapper.findByTitle(title);
        QueryWrapper<Permission> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("title", title);
        return permissionMapper.selectList(queryWrapper);
    }

    @Override
    public List<Permission> findByTitleLikeOrderBySortOrder(String title) {

//        return permissionMapper.findByTitleLikeOrderBySortOrder(title);
        QueryWrapper<Permission> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("title", title).orderByAsc("sort_order");
        return permissionMapper.selectList(queryWrapper);
    }
}