package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Experiment;
import com.hbsd._3dsy.st.entity.Groupexam;
import com.hbsd._3dsy.st.mapper.ExperimentMapper;
import com.hbsd._3dsy.st.mapper.GroupexamMapper;
import com.hbsd._3dsy.st.service.IGroupexamService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang.StringUtils;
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
public class GroupexamServiceImpl extends ServiceImpl<GroupexamMapper, Groupexam> implements IGroupexamService {
    @Resource
    GroupexamMapper groupexamMapper;

    @Override
    public IPage<Groupexam> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Groupexam> page = new Page<Groupexam>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Groupexam> queryWrapper = new QueryWrapper<Groupexam>();

        if (StringUtils.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("tp.tp_name", searchVo.get("name"));
        }

        if (StringUtils.isNotBlank(searchVo.get("orgYuanId"))) {
            queryWrapper.eq("sg.org_yuan_id", searchVo.get("orgYuanId"));
        }

        if (StringUtils.isNotBlank(searchVo.get("orgXiId"))) {
            queryWrapper.eq("sg.org_xi_id", searchVo.get("orgXiId"));
        }

        if (StringUtils.isNotBlank(searchVo.get("orgId"))) {
            queryWrapper.eq("sg.org_id", searchVo.get("orgId"));
        }

        if (StringUtils.isNotBlank(searchVo.get("state"))) {
            queryWrapper.eq("sg.state", searchVo.get("state"));
        }
        //筛选delete信息为 0 的
        queryWrapper.eq("sg.deleted", 0);
        //根据创建时间来进行排序
        queryWrapper.orderByDesc("sg.create_time");

        //分页查询实验管理信息
        IPage<Groupexam> athleteBOIPage = null;
        try {
            athleteBOIPage = groupexamMapper.findPage(page, queryWrapper);
        } catch (Exception e) {

        }

        return athleteBOIPage;
    }

}
