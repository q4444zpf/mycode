package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Notice;
import com.hbsd._3dsy.st.entity.Organization;
import com.hbsd._3dsy.st.mapper.NoticeMapper;
import com.hbsd._3dsy.st.mapper.OrganizationMapper;
import com.hbsd._3dsy.st.service.IOrganizationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Map;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@Service
public class OrganizationServiceImpl extends ServiceImpl<OrganizationMapper, Organization> implements IOrganizationService {
    @Resource
    OrganizationMapper organizationMapper;

    @Override
    public IPage<Organization> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Organization> page = new Page<Organization>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Organization> queryWrapper = new QueryWrapper<Organization>();
        if (StrUtil.isNotBlank(searchVo.get("seachcode"))) {
            queryWrapper.like("t.org_name", searchVo.get("seachcode"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgType"))) {
            queryWrapper.eq("t.org_type", searchVo.get("orgType"));
        }
        if (StrUtil.isNotBlank(searchVo.get("state"))) {
            queryWrapper.eq("t.state", searchVo.get("state"));
        }
        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);

        //根据创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        //分页查询学期信息
        IPage<Organization> athleteBOIPage = null;
        try {
            athleteBOIPage = organizationMapper.findPage(page, queryWrapper);
        } catch (Exception e) {
            //throw e;
        }
        return athleteBOIPage;
    }
}
