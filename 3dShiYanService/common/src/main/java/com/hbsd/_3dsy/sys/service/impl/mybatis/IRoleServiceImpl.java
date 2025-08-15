package com.hbsd._3dsy.sys.service.impl.mybatis;

import cn.hutool.core.util.StrUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.entity.Role;
import com.hbsd._3dsy.sys.mapper.RoleMapper;
import com.hbsd._3dsy.sys.service.mybatis.IRoleService;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
@DS("sysdb")
public class IRoleServiceImpl extends ServiceImpl<RoleMapper, Role>
        implements IRoleService {
    @Resource
    private RoleMapper roleMapper;

    @Override
    public IPage<Role> findPage(SearchVo searchVo, Pageable pageable) {

        //分页器对象
        IPage<Role> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<Role>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());


        //条件构造器对象
        QueryWrapper<Role> queryWrapper = new QueryWrapper<Role>();

        //入参
        // 接收人id
        if (StrUtil.isNotBlank(searchVo.getTitle())) {
            queryWrapper.like("sr.name", searchVo.getTitle());
        }

        if (StrUtil.isNotBlank(searchVo.getType())) {
            queryWrapper.like("sr.data_type", searchVo.getType());
        }

        queryWrapper.eq("sr.deleted", 0);
        queryWrapper.orderByDesc("sr.create_time");

        IPage<Role> athleteBOIPage = null;
        try {
            athleteBOIPage = roleMapper.findPage(page, queryWrapper);
        } catch (Exception e) {
            //            throw e;
        }
        return athleteBOIPage;
    }

    @Override
    public List<Role> GetByName(String name) {
        return roleMapper.GetByName(name);
    }
}
