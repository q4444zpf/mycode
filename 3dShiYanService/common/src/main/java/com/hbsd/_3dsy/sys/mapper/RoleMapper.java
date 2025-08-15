package com.hbsd._3dsy.sys.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.sys.entity.Role;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 角色 Mapper 接口
 * </p>
 *
 * @author q4444zpf
 * @since 2019-09-15
 */
public interface RoleMapper extends BaseMapper<Role> {

    IPage<Role> findPage(IPage<Role> page,
                         @Param("ew") QueryWrapper<Role> queryWrapper)
            throws Exception;

    List<Role> GetByName(@Param("name") String name);

    Role getIdByName(String name);

}
