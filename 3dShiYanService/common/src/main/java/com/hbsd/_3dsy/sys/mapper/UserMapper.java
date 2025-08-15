package com.hbsd._3dsy.sys.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.sys.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 帐号 Mapper 接口
 * </p>
 *
 * @author q4444zpf
 * @since 2019-09-15
 */
public interface UserMapper extends BaseMapper<User> {

    //findPage
    IPage<User> findPage(IPage<User> page, @Param("ew") QueryWrapper<User> userQueryWrapper);
    IPage<User> findHuiZongPage(IPage<User> page, @Param("ew") QueryWrapper<User> userQueryWrapper);
    List<User> HuiZongs(@Param("ew") QueryWrapper<User> userQueryWrapper);

    List<String> findUserByRole(@Param("name1") String name1, @Param("name2") String name2);

    /**
     * 根据部门和角色名称，获取所属用户
     *
     * @param roleName
     * @param departmentCode
     * @return
     */
    List<User> findByRole(@Param("roleName") String roleName, @Param("departmentCode") String departmentCode);

    List<User> findByFuZeRen(@Param("departmentCode") String departmentCode);

    List<User> findByUsernameLikeAndStatus(String username, Integer status);

    User findByUsername(String username);

    List<User> findByUsernameLike(String username);

    List<User> findByDepartmentId(String departmentId);

    User findByToken(String token);

}
