package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Groupexam;
import com.hbsd._3dsy.st.entity.Interaction;
import com.hbsd._3dsy.st.mapper.GroupexamMapper;
import com.hbsd._3dsy.st.mapper.InteractionMapper;
import com.hbsd._3dsy.st.service.IInteractionService;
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
 * @author zpf
 * @since 2021-07-19
 */
@Service
public class InteractionServiceImpl extends ServiceImpl<InteractionMapper, Interaction> implements IInteractionService {
    @Resource
    InteractionMapper InteractionMapper;

    @Override
    public IPage<Interaction> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Interaction> page = new Page<Interaction>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Interaction> queryWrapper = new QueryWrapper<Interaction>();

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

        // 2. 条件-----------------根据实验名称(experName)筛选条件
        if (StrUtil.isNotBlank(searchVo.get("sourceName"))) {
            queryWrapper.like("ex.exper_name", searchVo.get("sourceName"));
        }
        if (StrUtil.isNotBlank(searchVo.get("sourceId"))) {
            queryWrapper.eq("t.source_id", searchVo.get("sourceId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("createUser"))) {
            queryWrapper.eq("t.create_user", searchVo.get("createUser"));
        }
        if (StrUtil.isNotBlank(searchVo.get("interType"))) {
            queryWrapper.eq("t.inter_type", searchVo.get("interType"));
        }

        // 置顶
//        if (StrUtil.isNotBlank(searchVo.get("istop"))) {
//            queryWrapper.eq("t.is_top", searchVo.get("istop"));
//        }

        //文章类型
//        if (StrUtil.isNotBlank(searchVo.get("category"))) {
//            queryWrapper.eq("t.category", searchVo.get("category"));
//        }

        //发布时间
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
        //根据创建时间来进行排序
        queryWrapper.orderByDesc("t.create_time");

        //分页查询实验管理信息
        IPage<Interaction> athleteBOIPage = null;
        try {
            athleteBOIPage = InteractionMapper.findPage(page, queryWrapper);
        } catch (Exception e) {

        }

        return athleteBOIPage;

    }
}
