package com.hbsd._3dsy.sys.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.dto.LoginDto;
import com.hbsd._3dsy.sys.entity.User;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 用户接口
 *
 * @author Exrickx
 */
//@CacheConfig(cacheNames = "user")
public interface UserService extends IService<User> {

    /**
     * 通过用户名获取用户
     *
     * @param username
     * @return
     */
//    @Cacheable(key = "#username")
    User findByUsername(String username);

    User findUsername(String username);

    /**
     * 通过手机获取用户
     *
     * @param token
     * @return
     */
    User findByToken(String token);

    User findPhone(String phone);

    /**
     * 多条件分页获取用户
     *
     * @param user
     * @param searchVo
     * @param pageable
     * @return
     */
    IPage<User> findByCondition(User user, SearchVo searchVo, Pageable pageable);


    /**
     * 通过部门id获取
     *
     * @param departmentId
     * @return
     */
    List<User> findByDepartmentId(String departmentId);

    /**
     * 通过用户名模糊搜索
     *
     * @param username
     * @return
     */
    List<User> findByUsernameLike(String username);

    User login(LoginDto loginInfo);


    /**
     * 通过用户名模糊搜索
     *
     * @param username
     * @param status
     * @return
     */
    List<User> findByUsernameLikeAndStatus(String username, Integer status);

    /**
     * 根据部门和角色名称，获取所属用户
     *
     * @param roleName
     * @param departmentCode
     * @return
     */
    List<User> findByRole(String roleName, String departmentCode);

    List<User> findByFuZeRen(String departmentCode);
}
