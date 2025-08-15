package com.hbsd._3dsy.sys.controller;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.entity.Role;
import com.hbsd._3dsy.sys.entity.RoleDepartment;
import com.hbsd._3dsy.sys.entity.RolePermission;
import com.hbsd._3dsy.sys.entity.UserRole;
import com.hbsd._3dsy.sys.service.RoleDepartmentService;
import com.hbsd._3dsy.sys.service.RolePermissionService;
import com.hbsd._3dsy.sys.service.RoleService;
import com.hbsd._3dsy.sys.service.UserRoleService;
import com.hbsd._3dsy.sys.service.mybatis.IRoleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Set;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@RestController
@RequestMapping("/sys/role")
@Api(tags = {"权限设置"})
public class RoleController {
    @Autowired
    private RoleService roleService;

    @Autowired
    private IRoleService iRoleService;

    @Autowired
    private UserRoleService userRoleService;

    @Autowired
    private RolePermissionService rolePermissionService;

    @Autowired
    private RoleDepartmentService roleDepartmentService;

    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private SecurityUtil securityUtil;

    @RequestMapping(value = "/getPage", method = RequestMethod.GET)
    @ApiOperation(value = "获取当前用户的消息")
    @LogRecord(name = "权限设置--查看分页", type = "")
    public ReturnData<IPage> getPage(@ModelAttribute SearchVo searchVo,
                                     @ModelAttribute PageVo pageVo) {
        IPage<Role> ipage = iRoleService.findPage(searchVo, PageUtil.initPage(pageVo));
        List<Role> list = ipage.getRecords();
        for (Role role : list) {
            // 角色拥有权限
            List<RolePermission> permissions = rolePermissionService.findByRoleId(role.getId());
            role.setPermissions(permissions);
            // 角色拥有数据权限
            List<RoleDepartment> departments = roleDepartmentService.findByRoleId(role.getId());
            role.setDepartments(departments);
        }
        return new ReturnData<IPage>().ok(ipage);
    }
    @RequestMapping(value = "/getListByType", method = RequestMethod.GET)
    @ApiOperation(value = "根据角色类型获取角色")
    public ReturnData<Object> getListByType(@RequestParam String type) {
        List<Role> list = roleService.getListByType(type);
        return new ResultUtil<Object>().setData(list);
    }
    // --根据id,获取信息
    @RequestMapping(value = "/get/{id}", method = RequestMethod.GET)
    @ApiOperation(value = "通过id获取")
    public ReturnData<Role> getDepartment(@PathVariable String id) {
        Role role = roleService.getById(id);
        return new ReturnData<Role>().ok(role);
    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    @ApiOperation(value = "保存数据")
    @LogRecord(name = "权限设置--保存数据", type = "")
    public ReturnData<Role> save(@RequestBody Role role) {
        role.setCreateUser(securityUtil.getCurrUser().getId());
        role.setCreateTime(new Date());
        roleService.save(role);
        return new ResultUtil<Role>().setData(role);
    }

    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ApiOperation(value = "更新数据")
    @LogRecord(name = "权限设置--编辑", type = "")
    public ReturnData<Role> edit(@RequestBody Role entity) {
        entity.setUpdateBy2(securityUtil.getCurrUser().getId());
        entity.setUpdateTime2(new Date());
        roleService.updateById(entity);
        return new ResultUtil<Role>().setData(entity);
    }

    @RequestMapping(value = "/delByIds/{ids}", method = RequestMethod.DELETE)
    @ApiOperation(value = "批量通过ids删除")
    @LogRecord(name = "权限设置--删除单个", type = "")
    public ReturnData<Object> delByIds(@PathVariable String[] ids) {

        for (String id : ids) {
            List<UserRole> list = userRoleService.findByRoleId(id);
            if (list != null && list.size() > 0) {
                return new ResultUtil<Object>().setErrorMsg("删除失败，包含正被用户使用关联的角色");
            }
        }
        for (String id : ids) {
            roleService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("批量通过id删除数据成功");
    }


    @RequestMapping(value = "/exist", method = RequestMethod.POST)
    @ApiOperation(value = "是否存在")
    @LogRecord(name = "权限设置--是否存在", type = "")
    public ReturnData<Object> existRole(@ModelAttribute Role role) {
        try {
            if (StrUtil.isNotBlank(role.getName())) {
                List<Role> list = iRoleService.GetByName(role.getName());
                if (list.size() > 0) {
                    return new ReturnData<Object>().ok(1);
                }
            }
            return new ReturnData<Object>().ok(0);
        } catch (Exception e) {
            return new ReturnData<Object>().error("查询失败");
        }
    }


    @RequestMapping(value = "/getAllList", method = RequestMethod.GET)
    @ApiOperation(value = "获取全部角色")
    public ReturnData<Object> roleGetAll() {
        // 判断当前角色，只有管理员才能查询所有角色，其他角色只能查询本人
        Boolean isChaoJiGuanLiYuan = false;
        List<Role> myRole = securityUtil.getCurrUser().getRoles();
        if (myRole.size() > 0) {
            for (int i = 0; i < myRole.size(); i++) {
                if (myRole.get(i).getName().equals("超级管理员")) {
                    isChaoJiGuanLiYuan = true;
                    break;
                }
            }
        }
        if (isChaoJiGuanLiYuan) {
            myRole = roleService.list();
        }
        return new ResultUtil<Object>().setData(myRole);
    }

    @RequestMapping(value = "/getAllByPage", method = RequestMethod.GET)
    @ApiOperation(value = "分页获取角色")
    public ReturnData<IPage<Role>> getRoleByPage(@ModelAttribute SearchVo searchVo, @ModelAttribute PageVo page) {
        //        System.out.printf(searchVo.getTitle());
        IPage<Role> list = roleService.findAll(PageUtil.initPage(page));
        for (Role role : list.getRecords()) {
            // 角色拥有权限
            List<RolePermission> permissions = rolePermissionService.findByRoleId(role.getId());
            role.setPermissions(permissions);
            // 角色拥有数据权限
            List<RoleDepartment> departments = roleDepartmentService.findByRoleId(role.getId());
            role.setDepartments(departments);
        }
        return new ResultUtil<IPage<Role>>().setData(list);
    }

    @RequestMapping(value = "/setDefault", method = RequestMethod.POST)
    @ApiOperation(value = "设置或取消默认角色")
    @LogRecord(name = "权限设置--设置或取消默认角色", type = "")
    public ReturnData<Object> setDefault(@RequestParam String id,
                                         @RequestParam Boolean isDefault) {

        Role role = roleService.getById(id);
        if (role == null) {
            return new ResultUtil<Object>().setErrorMsg("角色不存在");
        }
        role.setDefaultRole(isDefault);
        roleService.updateById(role);
        return new ResultUtil<Object>().setSuccessMsg("设置成功");
    }

    @RequestMapping(value = "/editRolePerm", method = RequestMethod.POST)
    @ApiOperation(value = "编辑角色分配菜单权限")
    @LogRecord(name = "权限设置--编辑角色分配菜单权限", type = "")
    public ReturnData<Object> editRolePerm(@RequestParam String roleId,
                                           @RequestParam(required = false) String[] permIds) {

        //分配新权限（先删除当前角色所有权限，再重复新分配所有权限）
        rolePermissionService.saveAll(roleId, permIds);

        //手动批量删除缓存
        Set<String> keysUser = redisTemplate.keys("user:" + "*");
        redisTemplate.delete(keysUser);
        Set<String> keysUserinfo = redisTemplate.keys("userinfo_" + "*");
        redisTemplate.delete(keysUserinfo);
        Set<String> keysUserRole = redisTemplate.keys("userRole:" + "*");
        redisTemplate.delete(keysUserRole);
        Set<String> keysUserPerm = redisTemplate.keys("userPermission:" + "*");
        redisTemplate.delete(keysUserPerm);
        Set<String> keysUserMenu = redisTemplate.keys("permission::userMenuList:*");
        redisTemplate.delete(keysUserMenu);
        String cache_Id = "userMenu_*";
        Set<String> keysUserMenus = redisTemplate.keys(cache_Id);
        redisTemplate.delete(keysUserMenus);
        return new ResultUtil<Object>().setData(null);
    }

    @RequestMapping(value = "/editRoleDep", method = RequestMethod.POST)
    @ApiOperation(value = "编辑角色分配数据权限")
    @LogRecord(name = "权限设置--编辑角色分配数据权限", type = "")
    public ReturnData<Object> editRoleDep(@RequestParam String roleId,
                                          @RequestParam Integer dataType,
                                          @RequestParam(required = false) String[] depIds) {

        Role r = roleService.getById(roleId);
        roleService.updateById(r);
        // 删除其关联数据权限
        roleDepartmentService.deleteByRoleId(roleId);
        // 分配新数据权限
        for (String depId : depIds) {
            RoleDepartment roleDepartment = new RoleDepartment();
            roleDepartment.setRoleId(roleId);
            roleDepartment.setDepartmentId(depId);
            roleDepartmentService.save(roleDepartment);
        }
        // 手动删除相关缓存
        Set<String> keys = redisTemplate.keys("department:" + "*");
        redisTemplate.delete(keys);
        Set<String> keysUserinfo = redisTemplate.keys("userinfo_" + "*");
        redisTemplate.delete(keysUserinfo);
        Set<String> keysUserRole = redisTemplate.keys("userRole:" + "*");
        redisTemplate.delete(keysUserRole);

        return new ResultUtil<Object>().setData(null);
    }

}
