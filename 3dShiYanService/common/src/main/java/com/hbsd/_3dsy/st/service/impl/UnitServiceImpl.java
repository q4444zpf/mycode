package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.entity.Unit;
import com.hbsd._3dsy.st.mapper.ClassMapper;
import com.hbsd._3dsy.st.mapper.UnitMapper;
import com.hbsd._3dsy.st.service.IUnitService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author jddkz
 * @since 2024-04-28
 */
@Service
public class UnitServiceImpl extends ServiceImpl<UnitMapper, Unit> implements IUnitService {
    @Resource
    UnitMapper unitMapper;

    @Override
    public IPage<Unit> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //分页器对象
        IPage<Unit> page = new Page<Unit>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Unit> queryWrapper = new QueryWrapper<Unit>();

        // 当前用户所属机构ID
//        String organizationId = securityApi.getCurrentUser(accessToken).getData().getOrganizationId();
//        if (StrUtil.isNotBlank(organizationId)) {
//            queryWrapper.eq("t.organization_id", organizationId);
//        }
//
//        // 系统管理员可以根据机构ID查询
//        if (StrUtil.isNotBlank(searchVo.get("organizationId"))) {
//            queryWrapper.eq("t.organization_id", searchVo.get("organizationId"));
//        }

        //2.条件----------------根据年级名称筛选条件
        if(StrUtil.isNotBlank(searchVo.get("unitName"))){
            queryWrapper.like("t.unit_name",searchVo.get("unitName"));
        }

        // 置顶
//        if (StrUtil.isNotBlank(searchVo.get("istop"))) {
//            queryWrapper.eq("t.is_top", searchVo.get("istop"));
//        }

        //文章类型
//        if (StrUtil.isNotBlank(searchVo.get("category"))) {
//            queryWrapper.eq("t.category", searchVo.get("category"));
//        }

        //3、发布时间
        if (StrUtil.isNotBlank(searchVo.get("startDate")) && StrUtil.isNotBlank(searchVo.get("endDate"))) {
            Date start = DateUtil.parse(searchVo.get("startDate"));
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.between("t.create_time", start, DateUtil.endOfDay(end));
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date start = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.gt("t.create_time", start);
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.lt("t.create_time", end);
        }

        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);
//        if (StrUtil.isNotBlank(searchVo.get("istop"))) {
//            if (searchVo.get("istop").equals("1")) {
//                queryWrapper.orderByDesc("t.top_time");
//            }
//        }

        //4、排序
        queryWrapper.orderByAsc("t.create_time");

        //分页查询学期信息
        IPage<Unit> athleteBOIPage = null;
        try {
            athleteBOIPage = unitMapper.findPage(page,queryWrapper);
        }catch (Exception e){

        }
        return athleteBOIPage;
    }

}
