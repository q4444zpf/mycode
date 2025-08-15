package com.hbsd._3dsy.utils;

import cn.hutool.core.util.StrUtil;
import com.google.gson.Gson;
import com.hbsd._3dsy.common.constant.CommonConstant;
import com.hbsd._3dsy.common.constant.SecurityConstant;
import com.hbsd._3dsy.common.properties.TokenProperties;
import com.hbsd._3dsy.common.vo.TokenUser;
import com.hbsd._3dsy.st.entity.Student;
import com.hbsd._3dsy.st.service.IStudentService;
import com.hbsd._3dsy.sys.entity.Department;
import com.hbsd._3dsy.sys.entity.Permission;
import com.hbsd._3dsy.sys.entity.Role;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.service.DepartmentService;
import com.hbsd._3dsy.sys.service.UserService;
import com.hbsd._3dsy.sys.service.mybatis.IUserRoleService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * @author Exrickx
 */
@Component
public class StudentSecurityUtil {

    @Autowired
    private IStudentService iStudentService;

    /**
     * 获取当前登录用户
     *
     * @return
     */
    public Student getCurrUser() {

        try {
            UserDetails user = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            Student newStudent = iStudentService.getStudentByUserName(user.getUsername());
            return newStudent;
        } catch (Exception ex) {
            throw ex;
        }


    }

}
