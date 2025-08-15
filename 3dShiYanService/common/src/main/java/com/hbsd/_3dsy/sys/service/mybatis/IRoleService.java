package com.hbsd._3dsy.sys.service.mybatis;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.entity.Role;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IRoleService extends IService<Role> {
    IPage<Role> findPage(SearchVo searchVo, Pageable pageable);

    List<Role> GetByName(String name);
}
