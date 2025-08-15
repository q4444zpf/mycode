package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.st.entity.Experexerc;
import com.hbsd._3dsy.st.entity.ExperexercChildAnsw;
import com.hbsd._3dsy.st.mapper.ExperexercChildAnswMapper;
import com.hbsd._3dsy.st.mapper.ExperexercMapper;
import com.hbsd._3dsy.st.service.IExperexercChildAnswService;
import org.apache.commons.lang.StringUtils;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zpf
 * @since 2023-12-19
 */
@Service
public class ExperexercChildAnswServiceImpl extends ServiceImpl<ExperexercChildAnswMapper, ExperexercChildAnsw> implements IExperexercChildAnswService {
    @Resource
    ExperexercChildAnswMapper experexercChildAnswMapper;

    @Override
    public IPage<ExperexercChildAnsw> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<ExperexercChildAnsw> page = new Page<ExperexercChildAnsw>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<ExperexercChildAnsw> queryWrapper = new QueryWrapper<ExperexercChildAnsw>();

        //2、条件------------根据实验类别名称(ecName)筛选条件

        if (StrUtil.isNotBlank(searchVo.get("isRight"))) {
            queryWrapper.eq("t.isRight", searchVo.get("isRight"));
        }
        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("t.title", searchVo.get("name"));
        }
        if (StrUtil.isNotBlank(searchVo.get("createUser"))) {
            queryWrapper.eq("t.create_user", searchVo.get("createUser"));
        }
        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);


        //根据创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        //分页查询学期信息
        IPage<ExperexercChildAnsw> athleteBOIPage = null;
        List<ExperexercChildAnsw> resultList = new ArrayList<>();
        try {
            athleteBOIPage = experexercChildAnswMapper.findPage(page, queryWrapper);
            athleteBOIPage.getRecords().forEach(item -> {
                if (!item.getUserAnswer().equals(item.getQuestAns())) {
                    resultList.add(item);
                }
            });

            athleteBOIPage.setRecords(resultList);
            athleteBOIPage.setTotal(resultList.size());
        } catch (Exception e) {
            String ss = e.getMessage();
        }
        return athleteBOIPage;
    }
}

