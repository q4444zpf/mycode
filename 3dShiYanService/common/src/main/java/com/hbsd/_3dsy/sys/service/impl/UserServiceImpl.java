package com.hbsd._3dsy.sys.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;

import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.dto.LoginDto;
import com.hbsd._3dsy.sys.service.UserService;
import com.hbsd._3dsy.sys.entity.Department;
import com.hbsd._3dsy.sys.entity.Permission;
import com.hbsd._3dsy.sys.entity.Role;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.mapper.DepartmentMapper;
import com.hbsd._3dsy.sys.mapper.PermissionMapper;
import com.hbsd._3dsy.sys.mapper.UserMapper;
import com.hbsd._3dsy.sys.mapper.UserRoleMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 帐号 服务实现类
 * </p>
 *
 * @author q4444zpf
 * @since 2019-09-15
 */

/**
 * 用户接口实现
 *
 * @author Exrickx
 */
@Slf4j
@Service
@Transactional
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    //@Autowired
    @Resource
    private UserMapper userMapper;

    //@Autowired
    @Resource
    private UserRoleMapper userRoleMapper;

    //@Autowired
    @Resource
    private PermissionMapper permissionMapper;

    @Resource
    private DepartmentMapper departmentMapper;

    @Autowired
    private SecurityUtil securityUtil;
    @Autowired
    private StringRedisTemplate redisTemplate;


    @Override
    public User findByUsername(String username) {

        User user = null;
        //根据用户名从redis中查询信息
        redisTemplate.delete("userinfo_" + username);
        String str = redisTemplate.opsForValue().get("userinfo_" + username);
        if (StringUtils.isNotBlank(str)) {
            user = new Gson().fromJson(str, new TypeToken<User>() {
            }.getType());

        } else {
            try {
                user = userMapper.findByUsername(username);
                if (user == null) {
                    return null;
                }
                // 关联部门
                if (StrUtil.isNotBlank(user.getDepartmentId())) {
                    Department department = departmentMapper.selectById(user.getDepartmentId());
                    if (department != null) {
                        user.setDepartmentTitle(department.getTitle());
                        user.setDepartmentCode(department.getDepartmentCode());
                        user.setDepartmentType(department.getDepartmentType());
                        String parentId = department.getParentId();
                    }
                }
                // 关联角色
                List<Role> roleList = userRoleMapper.findByUserId(user.getId());
                user.setRoles(roleList);
                // 关联权限菜单 (这个改为了登录时查询)
                //                List<Permission> permissionList = permissionMapper.findByUserId(user.getId());
                List<Permission> permissionList = new ArrayList<>();
                user.setPermissions(permissionList);
                //将信息放到redis中
                redisTemplate.opsForValue().set("userinfo_" + username, new Gson().toJson(user));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        // 从配置文件中，获取当前城市
//        user.setNowCityName(cityconfig.getNowCityName());
//        user.setNowCityCode(cityconfig.getNowCityCode());
//        user.setLicenseCode(cityconfig.getLicenseCode());
        return user;
    }

    @Override
    public User findUsername(String username) {
        List<User> userList = userMapper.selectList(new QueryWrapper<User>().eq("user_name", username));
        if (userList.size() > 0) {
            return userList.get(0);
        }
        return null;
    }

    @Override
    public User findPhone(String phone) {
        List<User> userList = userMapper.selectList(new QueryWrapper<User>().eq("phone", phone));
        if (userList.size() > 0) {
            return userList.get(0);
        }
        return null;
    }




    @Override
    public User findByToken(String token) {
        return userMapper.findByToken(token);
    }


    @Override
    public IPage<User> findByCondition(User user, SearchVo searchVo, Pageable pageable) {

        IPage<User> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<User>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        //模糊搜素
        if (StrUtil.isNotBlank(user.getUsername())) {
            // list.add(cb.like(usernameField, '%' + user.getUsername() + '%'));
            userQueryWrapper.like("su.user_name", user.getUsername());
        }
        //模糊搜素
        if (StrUtil.isNotBlank(user.getName())) {
            // list.add(cb.like(usernameField, '%' + user.getUsername() + '%'));
            userQueryWrapper.like("su.name", user.getName());
        }

        //部门
        if (StrUtil.isNotBlank(user.getDepartmentId())) {
            // list.add(cb.equal(departmentIdField, user.getDepartmentId()));
            userQueryWrapper.eq("su.department_id", user.getDepartmentId());
        }
        //状态
        if (user.getEnabled() != null) {
            // list.add(cb.equal(statusField, user.getEnabled()));
            userQueryWrapper.eq("su.enabled", user.getEnabled());
        }
        if (searchVo.getState() != null) {
            // list.add(cb.equal(statusField, user.getEnabled()));
            userQueryWrapper.eq("su.state", user.getState());
        }
        //创建时间
        if (StrUtil.isNotBlank(searchVo.getStartDate()) && StrUtil.isNotBlank(searchVo.getEndDate())) {
            Date start = DateUtil.parse(searchVo.getStartDate());
            Date end = DateUtil.parse(searchVo.getEndDate());
            //list.add(cb.between(createTimeField, start, DateUtil.endOfDay(end)));
            userQueryWrapper.between("su.create_time", start, end);
        }
        if (StrUtil.isNotBlank(user.getDepartmentCode())) {
            userQueryWrapper.likeRight("dp.department_code", user.getDepartmentCode());
        }
        if (StrUtil.isNotBlank(searchVo.getType())) {
            userQueryWrapper.like("su.user_type", searchVo.getType());
        }

        userQueryWrapper.eq("su.deleted", 0);
        userQueryWrapper.orderByDesc("su.create_time");
        try {
            page = userMapper.findPage(page, userQueryWrapper);
        } catch (Exception e) {
            throw e;
        }
        return page;
    }

    @Override
    public List<User> findByDepartmentId(String departmentId) {

        return userMapper.findByDepartmentId(departmentId);
    }

    @Override
    public List<User> findByUsernameLike(String username) {
        return userMapper.findByUsernameLike(username);
    }

    @Override
    public User login(LoginDto loginInfo) {
        User user = userMapper.findByUsername(loginInfo.getUsername());
        if (user == null) {
            return null;
        }
        // 关联部门
        if (StrUtil.isNotBlank(user.getDepartmentId())) {
            Department department = departmentMapper.selectById(user.getDepartmentId());
            if (department != null) {
                user.setDepartmentTitle(department.getTitle());
                String parentId = department.getParentId();
                if (!parentId.equals("-1")) {
                    Department parentDepartment = departmentMapper.selectById(parentId);
                    if (parentDepartment != null) {
                        user.setDepartmentTitle(parentDepartment.getTitle() + department.getTitle());
                    }

                }

                user.setDepartmentCode(department.getDepartmentCode());
            }
        }
        // 关联角色
        List<Role> roleList = userRoleMapper.findByUserId(user.getId());
        user.setRoles(roleList);
        // 关联权限菜单
        List<Permission> permissionList = permissionMapper.findByUserId(user.getId());
        user.setPermissions(permissionList);
        return user;
    }


    @Override
    public List<User> findByUsernameLikeAndStatus(String username, Integer status) {
        return userMapper.findByUsernameLikeAndStatus(username, status);
    }


    @Override
    public List<User> findByRole(String roleName, String departmentCode) {
        return userMapper.findByRole(roleName, departmentCode);
    }

    /**
     * 获取部门负责人
     *
     * @param departmentCode
     * @return
     */
    @Override
    public List<User> findByFuZeRen(String departmentCode) {
        return userMapper.findByFuZeRen(departmentCode);
    }


}
