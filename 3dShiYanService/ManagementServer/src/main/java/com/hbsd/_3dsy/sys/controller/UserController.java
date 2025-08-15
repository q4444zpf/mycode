package com.hbsd._3dsy.sys.controller;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.hbsd._3dsy.annotation.LogRecord;
import com.hbsd._3dsy.common.constant.CommonConstant;
import com.hbsd._3dsy.common.exception.XbootException;
import com.hbsd._3dsy.common.r.ReturnData;
import com.hbsd._3dsy.common.utils.PageUtil;
import com.hbsd._3dsy.common.utils.ResultUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.entity.Department;
import com.hbsd._3dsy.sys.entity.Role;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.entity.UserRole;
import com.hbsd._3dsy.sys.service.DepartmentService;
import com.hbsd._3dsy.sys.service.RoleService;
import com.hbsd._3dsy.sys.service.UserRoleService;
import com.hbsd._3dsy.sys.service.UserService;
import com.hbsd._3dsy.sys.service.mybatis.IUserRoleService;
import com.hbsd._3dsy.sys.service.mybatis.IUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.*;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@Slf4j
@RestController
@RequestMapping("/sys/user")
@Api(tags = {"用户管理"})
public class UserController {
    @Autowired
    private RoleService roleService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private IUserRoleService iUserRoleService;

    @Autowired
    private UserRoleService userRoleService;

    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private SecurityUtil securityUtil;
    @Autowired
    UserService userService;

    @Autowired
    IUserService iUserService;


//    @PostMapping(value = "/login")
//    @ApiOperation(value = "登录", notes = "登录")
//    public ReturnData<String> login(@RequestBody LoginDto loginInfo) {
//        // 正式程序
//        User u = userService.login(loginInfo);
//        if (u == null) {
//            return new ReturnData<String>().error("登录失败，用户名密码不正确！");
//        }
//        // 登录后台
//        String accessToken = securityUtil.getToken(u.getUsername(), true);
//        return new ReturnData<String>().ok(accessToken);
//    }

    @GetMapping(value = "/getCurrentUserInfo")
    @ApiOperation(value = "根据token获取用户信息", notes = "根据token获取用户信息")
    @LogRecord(name = "用户管理--根据token获取用户信息", type = "")
    public ReturnData<User> getCurrentUserInfo() {
        User u = securityUtil.getCurrUser();

        u.setPassword(null);
        // 返回当前用户信息
        return new ReturnData<User>().ok(u);
    }
    @PostMapping(value = "/getteachers")
    @ApiOperation(value = "获得老师列表", notes = "获得老师列表")
    @LogRecord(name = "用户管理--获得老师列表", type = "")
    public ReturnData<Object> getteachers(@RequestBody User user) {
        QueryWrapper<User> queryWrapper=new QueryWrapper<User>();
        if(StringUtils.isNotEmpty(user.getOrgYuanId())){
            queryWrapper.eq("org_yuan_id",user.getOrgYuanId());
        }
        if(StringUtils.isNotEmpty(user.getOrgXiId())){
            queryWrapper.eq("org_xi_id",user.getOrgXiId());
        }
        if(StringUtils.isNotEmpty(user.getOrgId())){
            queryWrapper.eq("org_id",user.getOrgId());
        }
        if(StringUtils.isNotEmpty(user.getCurrId())){
            queryWrapper.eq("curr_id",user.getCurrId());
        }
        if(StringUtils.isNotEmpty(user.getClassId())){
            queryWrapper.eq("class_id",user.getClassId());
        }
        if(StringUtils.isNotEmpty(user.getTermId())){
            queryWrapper.eq("term_id",user.getTermId());
        }
       List<User> users=userService.list(queryWrapper);


        return new ReturnData<Object>().ok(users);
    }
    @PostMapping(value = "/logout")
    @ApiOperation(value = "退出", notes = "退出")
    @LogRecord(name = "用户管理--退出", type = "")
    public ReturnData<User> logout() {
        return new ReturnData<User>().okSetMsg("");
    }

    @RequestMapping(value = "/info", method = RequestMethod.GET)
    @ApiOperation(value = "获取当前登录用户接口")
    public ReturnData<User> getUserInfo() {

        User u = securityUtil.getCurrUser();
        u.setPassword(null);
        return new ResultUtil<User>().setData(u);
    }

    @RequestMapping(value = "/unlock", method = RequestMethod.POST)
    @ApiOperation(value = "解锁验证密码")
    @LogRecord(name = "用户管理--解锁验证密码", type = "")
    public ReturnData<Object> unLock(@RequestParam String password) {

        User u = securityUtil.getCurrUser();
        if (!new BCryptPasswordEncoder().matches(password, u.getPassword())) {
            return new ResultUtil<Object>().setErrorMsg("密码不正确");
        }
        return new ResultUtil<Object>().setData(null);
    }


    @RequestMapping(value = "/resetPass", method = RequestMethod.POST)
    @ApiOperation(value = "重置密码")
    @LogRecord(name = "用户管理--重置密码", type = "")
    public ReturnData<Object> resetPass(@RequestParam String[] ids) {

        for (String id : ids) {
            User u = userService.getById(id);
            // 在线DEMO所需
            if ("test".equals(u.getUsername()) || "test2".equals(u.getUsername()) || "admin".equals(u.getUsername())) {
                throw new XbootException("测试账号及管理员账号不得重置");
            }
            u.setPassword(new BCryptPasswordEncoder().encode("123456789a~"));
            userService.updateById(u);
            redisTemplate.delete("user::" + u.getUsername());
        }
        return ResultUtil.success("操作成功");
    }

    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ApiOperation(value = "修改用户自己资料", notes = "用户名密码不会修改 需要username更新缓存")
    @CacheEvict(key = "#u.username")
    @LogRecord(name = "用户管理--修改用户自己资料", type = "")
    public ReturnData<Object> editOwn(@RequestBody User u) {

        User old = securityUtil.getCurrUser();
        u.setUsername(old.getUsername());
        //        u.setPassword(old.getPassword());
        boolean succeed = userService.updateById(u);
        if (!succeed) {
            return new ResultUtil<Object>().setErrorMsg("修改失败");
        }
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    @PostMapping(value = "/admin/edit")
    @ApiOperation(value = "管理员修改资料", notes = "需要通过id获取原用户信息 需要username更新缓存")
    @LogRecord(name = "用户管理--编辑", type = "")
    public ReturnData<Object> edit(@RequestBody User u) {

        User old = userService.getById(u.getId());
        // 若修改了用户名
        if (!old.getUsername().equals(u.getUsername())) {
            // 若修改用户名删除原用户名缓存
            redisTemplate.delete("user::" + old.getUsername());
            redisTemplate.delete("userinfo_" + old.getUsername());

            // 判断新用户名是否存在
            if (userService.findByUsername(u.getUsername()) != null) {
                return new ResultUtil<Object>().setErrorMsg("该用户名已存在");
            }
        }

        u.setPassword(old.getPassword());
        boolean succeed = userService.updateById(u);
        if (!succeed) {
            return new ResultUtil<Object>().setErrorMsg("修改失败");
        }
        //删除该用户角色
        userRoleService.deleteByUserId(u.getId());
        // 重新添加
        UserRole ur = new UserRole();
        ur.setRoleId(u.getRoleId());
        ur.setUserId(u.getId());
        ur.setCreateTime(new Date());
        userRoleService.save(ur);

        //手动删除缓存
        redisTemplate.delete("userRole::" + u.getId());
        redisTemplate.delete("userRole::depIds:" + u.getId());
        redisTemplate.delete("userPermission::" + u.getId());
        redisTemplate.delete("permission::userMenuList:" + u.getId());
        redisTemplate.delete("userinfo_" + u.getUsername());
        return new ResultUtil<Object>().setSuccessMsg("修改成功");
    }

    /**
     * 线上demo不允许测试账号改密码
     *
     * @param password
     * @param newPass
     * @return
     */
    @RequestMapping(value = "/modifyPass", method = RequestMethod.POST)
    @ApiOperation(value = "修改密码")
    @LogRecord(name = "用户管理--修改密码", type = "")
    public ReturnData<Object> modifyPass(@ApiParam("旧密码") @RequestParam String password,
                                         @ApiParam("新密码") @RequestParam String newPass,
                                         @ApiParam("密码强度") @RequestParam String passStrength) {

        User user = securityUtil.getCurrUser();
        //在线DEMO所需
        if ("test".equals(user.getUsername()) || "test2".equals(user.getUsername())) {
            return new ResultUtil<Object>().setErrorMsg("演示账号不支持修改密码");
        }

        if (!new BCryptPasswordEncoder().matches(password, user.getPassword())) {
            return new ResultUtil<Object>().setErrorMsg("密码不正确");
        }

        user.setPassword(new BCryptPasswordEncoder().encode(newPass));
        userService.updateById(user);
        //手动更新缓存
        redisTemplate.delete("user::" + user.getUsername());
        redisTemplate.delete("userinfo_" + user.getUsername());
        return new ResultUtil<Object>().setSuccessMsg("修改密码成功");
    }


    @RequestMapping(value = "/getByCondition", method = RequestMethod.GET)
    @ApiOperation(value = "多条件分页获取用户列表")
    public ReturnData<IPage> getByCondition(@ModelAttribute User user,
                                            @ModelAttribute SearchVo searchVo,
                                            @ModelAttribute PageVo pageVo) {

        IPage<User> page = userService.findByCondition(user, searchVo, PageUtil.initPage(pageVo));

        for (User u : page.getRecords()) {
            // 关联部门
            if (StrUtil.isNotBlank(u.getDepartmentId())) {
                Department department = departmentService.getById(u.getDepartmentId());
                if (department != null) {
                    u.setDepartmentTitle(department.getTitle());
                }
            }
            // 关联角色
            List<Role> list = iUserRoleService.findByUserId(u.getId());
            u.setRoles(list);
            u.setPassword(null);
        }
        return new ResultUtil<IPage>().setData(page);
    }
    @RequestMapping(value = "/HuiZongPage", method = RequestMethod.GET)
    @ApiOperation(value = "获取用户汇总列表")
    public ReturnData<IPage> HuiZongPage(@RequestParam Map<String, String> searchVo, @ModelAttribute PageVo pageVo, @RequestHeader String accessToken) {
        IPage<User> ipage = iUserService.HuiZongPage(searchVo, PageUtil.initPage(pageVo));
        return new ReturnData<IPage>().ok(ipage);
    }
    @RequestMapping(value = "/HuiZongs", method = RequestMethod.GET)
    @ApiOperation(value = "获取首页用户汇总列表")
    public ReturnData<List> HuiZongs(@RequestParam Map<String, String> searchVo,  @RequestHeader String accessToken) {
        List<User> ipage = iUserService.HuiZongs(searchVo);
        return new ReturnData<List>().ok(ipage);
    }

    @RequestMapping(value = "/getPage", method = RequestMethod.GET)
    @ApiOperation(value = "获取当前用户的列表")
    public ReturnData<IPage> getPage(@ModelAttribute SearchVo searchVo,
                                     @ModelAttribute PageVo pageVo) {
        IPage<User> ipage = iUserService.findPage(searchVo, PageUtil.initPage(pageVo));
        List<User> list = ipage.getRecords();
        for (User uv : list) {
            // 关联角色
            List<Role> r_list = iUserRoleService.findByUserId(uv.getId());
            if (r_list.size() > 0) {
                uv.setRoles(r_list);
                String roleName = "";
                List<String> rolesarry = new ArrayList<>();
                for (Role r : r_list) {
                    rolesarry.add(r.getId());
                    roleName = roleName + r.getName() + ",";
                }
                uv.setRolesarry(rolesarry);
                uv.setRoleId(r_list.get(0).getId());
                roleName = roleName.substring(0, roleName.length() - 1);
                uv.setRolesName(roleName);
            }
            uv.setPassword(null);
        }
        return new ReturnData<IPage>().ok(ipage);
    }


    @RequestMapping(value = "/getByDepartmentId/{departmentId}", method = RequestMethod.GET)
    @ApiOperation(value = "多条件分页获取用户列表")
    public ReturnData<List<User>> getByCondition(@PathVariable String departmentId) {

        List<User> list = userService.findByDepartmentId(departmentId);
        list.forEach(u -> {
            u.setPassword(null);
        });
        return new ResultUtil<List<User>>().setData(list);
    }

    @RequestMapping(value = "/searchByName/{username}", method = RequestMethod.GET)
    @ApiOperation(value = "通过用户名搜索用户")
    public ReturnData<List<User>> searchByName(@PathVariable String username) throws UnsupportedEncodingException {

        List<User> list = userService.findByUsernameLikeAndStatus("%" + URLDecoder.decode(username, "utf-8") + "%", CommonConstant.STATUS_NORMAL);
        return new ResultUtil<List<User>>().setData(list);
    }

    @RequestMapping(value = "/getAll", method = RequestMethod.GET)
    @ApiOperation(value = "获取全部用户数据")
    public ReturnData<List<User>> getByCondition() {

        List<User> list = userService.list();
        for (User u : list) {
            // 关联部门
            if (StrUtil.isNotBlank(u.getDepartmentId())) {
                Department department = departmentService.getById(u.getDepartmentId());
                u.setDepartmentTitle(department.getTitle());
            }
            u.setPassword(null);
        }
        return new ResultUtil<List<User>>().setData(list);
    }

    @PostMapping(value = "/admin/add")
    @ApiOperation(value = "添加用户")
    @LogRecord(name = "用户管理--添加用户", type = "")
    public ReturnData<Object> regist(@RequestBody User u) {

        if (StrUtil.isBlank(u.getUsername())) {
            return new ResultUtil<Object>().setErrorMsg("用户名不能为空");
        }

        if (userService.findUsername(u.getUsername()) != null) {
            return new ResultUtil<Object>().setErrorMsg("该用户名已被注册");
        }
        if (userService.findPhone(u.getPhone()) != null) {
            return new ResultUtil<Object>().setErrorMsg("手机号" + u.getPhone() + "已被注册");
        }

        String encryptPass = new BCryptPasswordEncoder().encode("000000");
        u.setPassword(encryptPass);
        u.setStatus(1);
        u.setEnabled(1);
        u.setDeleted(0);
        u.setCreateTime(new Date());
//        u.setCreateUser(securityUtil.getCurrUser().getId());
        boolean succeed = userService.save(u);
        if (!succeed) {
            return new ResultUtil<Object>().setErrorMsg("添加失败");
        }
        UserRole ur = new UserRole();
        ur.setRoleId(u.getRoleId());
        ur.setUserId(u.getId());
        ur.setCreateTime(new Date());
        userRoleService.save(ur);

        return new ResultUtil<Object>().setSuccessMsg("添加成功");
    }

    @RequestMapping(value = "/admin/disable/{userId}", method = RequestMethod.POST)
    @ApiOperation(value = "后台禁用用户")
    @LogRecord(name = "用户管理--后台禁用用户", type = "")
    public ReturnData<Object> disable(@ApiParam("用户唯一id标识") @PathVariable String userId) {

        User user = userService.getById(userId);
        if (user == null) {
            return new ResultUtil<Object>().setErrorMsg("通过userId获取用户失败");
        }
        user.setStatus(CommonConstant.USER_STATUS_LOCK);
        user.setEnabled(0);
        userService.updateById(user);
        //手动更新缓存
        redisTemplate.delete("user::" + user.getUsername());
        return new ResultUtil<Object>().setSuccessMsg("操作成功");
    }

    @RequestMapping(value = "/admin/enable/{userId}", method = RequestMethod.POST)
    @ApiOperation(value = "后台启用用户")
    @LogRecord(name = "用户管理--后台启用用户", type = "")
    public ReturnData<Object> enable(@ApiParam("用户唯一id标识") @PathVariable String userId) {

        User user = userService.getById(userId);
        if (user == null) {
            return new ResultUtil<Object>().setErrorMsg("通过userId获取用户失败");
        }
        user.setStatus(CommonConstant.USER_STATUS_NORMAL);
        user.setEnabled(1);
        userService.updateById(user);
        //手动更新缓存
        redisTemplate.delete("user::" + user.getUsername());
        return new ResultUtil<Object>().setSuccessMsg("操作成功");
    }

    @RequestMapping(value = "/delByIds/{ids}", method = RequestMethod.DELETE)
    @ApiOperation(value = "批量通过ids删除")
    @LogRecord(name = "用户管理--批量删除", type = "")
    public ReturnData<Object> delAllByIds(@PathVariable String[] ids) {

        for (String id : ids) {
            User u = userService.getById(id);
            //删除相关缓存
            redisTemplate.delete("user::" + u.getUsername());
            redisTemplate.delete("userinfo_" + u.getUsername());
            redisTemplate.delete("userRole::" + u.getId());
            redisTemplate.delete("userRole::depIds:" + u.getId());
            redisTemplate.delete("permission::userMenuList:" + u.getId());
            Set<String> keys = redisTemplate.keys("department::*");
            redisTemplate.delete(keys);

            userService.removeById(id);

            //删除关联角色
            userRoleService.deleteByUserId(id);
        }
        return new ResultUtil<Object>().setSuccessMsg("批量通过id删除数据成功");
    }


}
