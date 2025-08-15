package com.hbsd._3dsy.sys.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbsd._3dsy.sys.entity.Role;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.entity.UserRole;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author Exrickx
 */
public interface UserRoleMapper extends BaseMapper<UserRole> {

    /**
     * 通过用户id获取
     *
     * @param userId
     * @return
     */
    List<Role> findByUserId(@Param("userId") String userId);

    /**
     * 通过用户id获取用户角色关联的部门数据
     *
     * @param userId
     * @return
     */
    List<String> findDepIdsByUserId(@Param("userId") String userId);

    List<User> findUserByDepartmentCode(@Param("roleId") String roleId, @Param("departmentCode") String departmentCode);

    void deleteUserRolelByUid(@Param("userId") String userId);

}
