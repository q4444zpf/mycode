package com.hbsd._3dsy.sys.controller;


import cn.hutool.core.util.StrUtil;
import com.google.gson.Gson;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.constant.CommonConstant;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.sys.entity.Permission;
import com.hbsd._3dsy.sys.entity.Role;
import com.hbsd._3dsy.sys.entity.RolePermission;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.service.PermissionService;
import com.hbsd._3dsy.sys.service.RolePermissionService;
import com.hbsd._3dsy.sys.utils.VoUtil;
import com.hbsd._3dsy.sys.vo.MenuVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@RestController
@RequestMapping("/sys/permission")
@Api(tags = {"权限菜单设置"})
public class PermissionController {
    @Autowired
    private PermissionService permissionService;

    @Autowired
    private RolePermissionService rolePermissionService;


    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private SecurityUtil securityUtil;


    @RequestMapping(value = "/getMenuList", method = RequestMethod.GET)
    @ApiOperation(value = "获取用户页面菜单数据")
    public ReturnData<List<MenuVo>> getAllMenuList() {
        List<MenuVo> menuList = new ArrayList<>();
        try {
            // 读取缓存
            User u = securityUtil.getCurrUser();
            String currentUserId = u.getId();
            String cache_Id = "userMenu_" + currentUserId;
            String str = redisTemplate.opsForValue().get(cache_Id);
            if (StrUtil.isNotBlank(str) && !str.equals("[]")) {
                menuList = new Gson().fromJson(str, menuList.getClass());
            } else {
                // 所有菜单
                List<Permission> allMenu = permissionService.findAll();
                // 当前用户菜单（用户所有权限 已排序去重）
                List<Permission> userMenu = permissionService.findByUserId(currentUserId);

                List<Permission> list = new ArrayList<>();
                menufileter(allMenu, userMenu, list); // 处理后的菜单

                // 筛选0级页面
                for (Permission p : list) {
                    if (CommonConstant.PERMISSION_NAV.equals(p.getType()) && CommonConstant.LEVEL_ZERO.equals(p.getLevel())) {
                        menuList.add(VoUtil.permissionToMenuVo(p));
                    }
                }
                for (MenuVo menuVo : menuList) {
                    addMenuChildern(list, menuVo);
                }
                menuList.sort((o1, o2) -> o1.getSortOrder().compareTo(o2.getSortOrder()));
                redisTemplate.opsForValue().set(cache_Id, new Gson().toJson(menuList));
            }
            // 缓存
            //redisTemplate.opsForValue().set(key, new Gson().toJson(menuList));
            return new ResultUtil<List<MenuVo>>().setData(menuList);
        } catch (Exception ex) {
            return new ResultUtil<List<MenuVo>>().setData(menuList);
        }
    }

    /**
     * 处理后的菜单
     *
     * @param source    allMenu 所有菜单
     * @param tag       userMenu 当前用户菜单
     * @param checkList list 空
     */
    private void menufileter(List<Permission> source, List<Permission> tag, List<Permission> checkList) {
        List<Permission> newPermission = new ArrayList<>();
        for (int i = 0; i < tag.size(); i++) {
            menuExist(tag.get(i), source, checkList);
        }
        checkList.sort((o1, o2) -> o1.getSortOrder().compareTo(o2.getSortOrder()));
    }

    /**
     * 查找当前菜单是否用户菜单，获取用户的子菜单属于此菜单
     */
    private void menuExist(Permission model, List<Permission> allList, List<Permission> checkList) {

        Permission parent0 = null; //爸爸
        if (checkList.stream().filter(o -> {
            return o.getId().equals(model.getId());
        }).count() == 0) {
            checkList.add(model);
        }
        for (int i = 0; i < allList.size(); i++) {

            if (StrUtil.isNotBlank(model.getParentId()) && allList.get(i).getId().equals(model.getParentId())) {
                parent0 = allList.get(i);
                Permission finalParent = parent0;
                if (checkList.stream().filter(o -> {
                    return o.getId().equals(finalParent.getId());
                }).count() == 0) {
                    checkList.add(parent0);
                }
                break;
            }
        }
        Permission parent1 = null; //爷爷
        if (parent0 != null) {
            for (int i = 0; i < allList.size(); i++) {

                if (StrUtil.isNotBlank(parent0.getParentId()) && allList.get(i).getId().equals(parent0.getParentId())) {
                    parent1 = allList.get(i);
                    Permission finalParent = parent1;
                    if (checkList.stream().filter(o -> {
                        return o.getId().equals(finalParent.getId());
                    }).count() == 0) {
                        checkList.add(parent1);
                    }
                    break;
                }
            }
        }
        Permission parent2 = null; //太爷爷
        if (parent1 != null) {
            for (int i = 0; i < allList.size(); i++) {

                if (StrUtil.isNotBlank(parent1.getParentId()) && allList.get(i).getId().equals(parent1.getParentId())) {
                    parent2 = allList.get(i);
                    Permission finalParent = parent2;
                    if (checkList.stream().filter(o -> {
                        return o.getId().equals(finalParent.getId());
                    }).count() == 0) {
                        checkList.add(parent2);
                    }
                    break;
                }
            }
        }
        Permission parent3 = null; //太太爷爷
        if (parent2 != null) {
            for (int i = 0; i < allList.size(); i++) {

                if (StrUtil.isNotBlank(parent2.getParentId()) && allList.get(i).getId().equals(parent2.getParentId())) {
                    parent3 = allList.get(i);
                    Permission finalParent = parent3;
                    if (checkList.stream().filter(o -> {
                        return o.getId().equals(finalParent.getId());
                    }).count() == 0) {
                        checkList.add(parent3);
                    }
                    break;
                }
            }
        }
    }


    void addMenuChildern(List<Permission> permissions, MenuVo menuVo) {
        //添加子页面
        List<MenuVo> secondMenu = new ArrayList<>();
        for (Permission me : permissions) {
            if (menuVo.getId().equals(me.getParentId()) && CommonConstant.PERMISSION_PAGE.equals(me.getType())) {
                secondMenu.add(VoUtil.permissionToMenuVo(me));
            }
        }
        menuVo.setChildren(secondMenu);
        //添加页面按钮

        List<String> permTypes = new ArrayList<>();
        for (Permission me : permissions) {
            if (menuVo.getId().equals(me.getParentId()) && CommonConstant.PERMISSION_OPERATION.equals(me.getType())) {
                permTypes.add(me.getButtonType());
            }
        }
        menuVo.setPermTypes(permTypes);

        for (MenuVo mv : menuVo.getChildren()) {
            addMenuChildern(permissions, mv);
        }
    }

    @RequestMapping(value = "/getAllList", method = RequestMethod.GET)
    @ApiOperation(value = "获取权限菜单树")
    public ReturnData<List<Permission>> getAllList() {
        List<Permission> allList = permissionService.findAllOrderBySortOrder();

        // 0级
        List<Permission> list0 = new ArrayList<Permission>();
        for (int i = 0; i < allList.size(); i++) {
            Permission permission = allList.get(i);
            if (permission.getLevel() == 0) {
                list0.add(permission);
            }
        }


        for (Permission p0 : list0) {
            // 一级
            List<Permission> list1 = new ArrayList<Permission>();
            for (int j = 0; j < allList.size(); j++) {
                Permission permission = allList.get(j);
                if (StrUtil.isNotBlank(permission.getParentId()) && permission.getParentId().equals(p0.getId())) {
                    list1.add(permission);
                }
            }

            p0.setChildren(list1);
            // 二级
            for (Permission p1 : list1) {
                List<Permission> children1 = new ArrayList<>();
                for (int k = 0; k < allList.size(); k++) {
                    Permission permission1 = allList.get(k);
                    if (StrUtil.isNotBlank(permission1.getParentId()) && permission1.getParentId().equals(p1.getId())) {
                        children1.add(permission1);
                    }
                }
                p1.setChildren(children1);
                // 三级
                for (Permission p2 : children1) {
                    List<Permission> children2 = new ArrayList<>();
                    for (int j = 0; j < allList.size(); j++) {
                        Permission permission2 = allList.get(j);
                        if (StrUtil.isNotBlank(permission2.getParentId()) && permission2.getParentId().equals(p2.getId())) {
                            children2.add(permission2);
                        }
                    }
                    p2.setChildren(children2);

                    // 四级
                    for (Permission p3 : children2) {
                        List<Permission> children3 = new ArrayList<>();
                        for (int q = 0; q < allList.size(); q++) {
                            Permission permission3 = allList.get(q);
                            if (StrUtil.isNotBlank(permission3.getParentId()) && permission3.getParentId().equals(p3.getId())) {
                                children3.add(permission3);
                            }
                        }
                        p3.setChildren(children3);
                    }
                }
            }
        }
        return new ResultUtil<List<Permission>>().setData(list0);
    }


    @PostMapping(value = "/findButtonByUserId")
    @ApiOperation(value = "根据路径获取当前页面按钮访问权限")
    @LogRecord(name = "权限菜单设置--根据路径获取当前页面按钮访问权限", type = "")
    public ReturnData<List<Permission>> findButtonByUserId(@RequestBody Permission permission) {
        List<Role> r_list = securityUtil.getCurrUser().getRoles();
        List<Permission> list = new ArrayList<>();
        boolean isAdmin = false;
        for (int i = 0; i < r_list.size(); i++) {
            if (r_list.get(i).getName().equals("超级管理员") || r_list.get(i).getName().equals("super_admin") || r_list.get(i).getName().equals("admin")) {
                isAdmin = true;
                break;
            }
        }
        if (isAdmin == true) {
            String[] button_arry = {"add", "edit", "delete", "view", "clear", "enable", "disable", "search", "upload", "output", "input", "editPerm", "setDefault", "audit", "cancelAudit", "release", "other"};
            for (int j = 0; j < button_arry.length; j++) {
                Permission p_model = new Permission();
                p_model.setButtonType(button_arry[j]);
                list.add(p_model);
            }
        } else {
            String path = permission.getPath();
            list = permissionService.findButtonByUserId(securityUtil.getCurrUser().getId(), path);
        }
        return new ResultUtil<List<Permission>>().setData(list);

    }

    @PostMapping(value = "/add")
    @ApiOperation(value = "添加")
    @LogRecord(name = "权限菜单设置--添加", type = "")
    public ReturnData<Permission> add(@RequestBody Permission permission) {
        // 判断拦截请求的操作权限按钮名是否已存在
        if (CommonConstant.PERMISSION_OPERATION.equals(permission.getType())) {
            List<Permission> list = permissionService.findByTitle(permission.getTitle());
            if (list != null && list.size() > 0) {
                return new ResultUtil<Permission>().setErrorMsg("名称已存在");
            }
        }

        List<Permission> list = permissionService.findByParth(permission.getPath());
        if (list != null && list.size() > 0) {
            return new ResultUtil<Permission>().setErrorMsg("路由路径已存在，不允许重复设置");
        }

        permission.setCreateUser(securityUtil.getCurrUser().getId());
        permissionService.save(permission);
        return new ResultUtil<Permission>().setData(permission);
    }

    @PostMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @LogRecord(name = "权限菜单设置--编辑", type = "")
    public ReturnData<Permission> edit(@RequestBody Permission permission) {

        // 判断拦截请求的操作权限按钮名是否已存在
        if (CommonConstant.PERMISSION_OPERATION.equals(permission.getType())) {
            // 若名称修改
            Permission p = permissionService.getById(permission.getId());
            if (!p.getTitle().equals(permission.getTitle())) {
                List<Permission> list = permissionService.findByTitle(permission.getTitle());
                if (list != null && list.size() > 0) {
                    return new ResultUtil<Permission>().setErrorMsg("名称已存在");
                }
            }
        }
        permissionService.updateById(permission);
        return new ResultUtil<Permission>().setData(permission);
    }

    @RequestMapping(value = "/delByIds/{ids}", method = RequestMethod.DELETE)
    @ApiOperation(value = "批量通过id删除")
    @LogRecord(name = "权限菜单设置--删除单个", type = "")
    public ReturnData<Object> delByIds(@PathVariable String[] ids) {
        for (String id : ids) {
            List<RolePermission> list = rolePermissionService.findByPermissionId(id);
            if (list != null && list.size() > 0) {
                return new ResultUtil<Object>().setErrorMsg("删除失败，包含正被角色使用关联的菜单或权限");
            }
        }
        for (String id : ids) {
            permissionService.removeById(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("批量通过id删除数据成功");
    }

    @RequestMapping(value = "/search", method = RequestMethod.GET)
    @ApiOperation(value = "搜索菜单")
    public ReturnData<List<Permission>> searchPermissionList(@RequestParam String title) {
        List<Permission> list = permissionService.findByTitleLikeOrderBySortOrder("%" + title + "%");
        return new ResultUtil<List<Permission>>().setData(list);
    }

    /**
     * @param userMenu 用户菜单
     * @param allMenu  所有菜单
     * @return
     */

    private List<Permission> getallParentMenu(List<Permission> userMenu, List<Permission> allMenu) {
        List<Permission> newPer = new ArrayList<>();
        // 查找所有父级
        for (Permission p : userMenu) {
            List<Permission> newList = getParentMenu(p, allMenu);
            newPer.addAll(newList);
        }

        // 去重
        List<Permission> result = new ArrayList<Permission>(newPer.size());
        for (Permission str : newPer) {
            if (!result.contains(str)) {
                result.add(str);
            }
        }
        newPer.clear();
        newPer.addAll(result);
        return newPer;
    }

    /**
     * 获取一个菜单的所有父级菜单
     *
     * @param menu
     * @param allMenu
     * @return
     */
    private List<Permission> getParentMenu(Permission menu, List<Permission> allMenu) {
        List<Permission> newPer = new ArrayList<>();
        newPer.add(menu);

        // --- 第一层
        Boolean firstFind = false;
        Permission menu_one = null;

        for (int i = 0; i < allMenu.size(); i++) {
            if (allMenu.get(i).getId().equals(menu.getParentId())) {
                menu_one = allMenu.get(i);
                newPer.add(menu_one);
                firstFind = true;
                break;
            }
        }
        if (firstFind) {

            // --- 第二层
            Boolean towFind = false;
            Permission menu_tow = null;
            for (int i = 0; i < allMenu.size(); i++) {
                if (allMenu.get(i).getId().equals(menu_one.getParentId())) {
                    menu_tow = allMenu.get(i);
                    newPer.add(menu_tow);
                    towFind = true;
                    break;
                }
            }
            if (towFind) {

                // --- 第三层
                Boolean threeFind = false;
                Permission menu_three = null;
                for (int i = 0; i < allMenu.size(); i++) {
                    if (allMenu.get(i).getId().equals(menu_tow.getParentId())) {
                        menu_three = allMenu.get(i);
                        newPer.add(menu_three);
                        threeFind = true;
                        break;
                    }
                }
                if (threeFind) {

                    // --- 第四层
                    Boolean fourFind = false;
                    Permission menu_four = null;
                    for (int i = 0; i < allMenu.size(); i++) {
                        if (allMenu.get(i).getId().equals(menu_three.getParentId())) {
                            menu_four = allMenu.get(i);
                            newPer.add(menu_four);
                            fourFind = true;
                            break;
                        }
                    }
                    if (fourFind) {

                        // --- 第五层
                        Boolean fiveFind = false;
                        Permission menu_five = null;
                        for (int i = 0; i < allMenu.size(); i++) {
                            if (allMenu.get(i).getId().equals(menu_four.getParentId())) {
                                menu_five = allMenu.get(i);
                                newPer.add(menu_five);
                                fiveFind = true;
                                break;
                            }
                        }
                    } // else 没找到，结束  第四层
                } // else 没找到，结束  第三层
            }  // else 没找到，结束 第二层
        } // else 没找到，结束 第一层
        return newPer;
    }
}
