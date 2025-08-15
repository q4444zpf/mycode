package com.hbsd._3dsy.sys.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.sys.entity.Role;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 角色接口
 * @author Exrickx
 */
public interface RoleService extends IService<Role> {

    /**
     * 获取默认角色
     * @param defaultRole
     * @return
     */
    List<Role> findByDefaultRole(Boolean defaultRole);

    IPage<Role> findAll(Pageable initPage);
    List<Role> getListByType(String type);

    /**
     * 根据name获取id
     */
    Role getIdByName(String name);
}
