package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.entity.TestPage;
import com.hbsd._3dsy.st.mapper.TestPageMapper;
import com.hbsd._3dsy.st.service.ITestPageService;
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
public class TestPageServiceImpl extends ServiceImpl<TestPageMapper, TestPage> implements ITestPageService {

    @Resource
    TestPageMapper testPageMapper;

    @Override
    public IPage<TestPage> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<TestPage> page = new Page<TestPage>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long)pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<TestPage> queryWrapper = new QueryWrapper<TestPage>();

        //2、条件---------------根据试卷名(tpName)筛选条件
        if(StrUtil.isNotBlank(searchVo.get("name"))){
            queryWrapper.like("t.tp_Name",searchVo.get("name"));
        }

        if(StrUtil.isNotBlank(searchVo.get("orgId"))){
            queryWrapper.eq("t.org_id",searchVo.get("orgId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgYuanId"))){
            queryWrapper.eq("t.org_yuan_id",searchVo.get("orgYuanId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgXiId"))){
            queryWrapper.eq("t.org_xi_id",searchVo.get("orgXiId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("classId"))){
            queryWrapper.eq("t.class_id",searchVo.get("classId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("termId"))){
            queryWrapper.eq("t.term_id",searchVo.get("termId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("currId"))){
            queryWrapper.eq("t.curr_id",searchVo.get("currId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("state"))){
            queryWrapper.eq("t.state",searchVo.get("state"));
        }
        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);
//        if (StrUtil.isNotBlank(searchVo.get("istop"))) {
//            if (searchVo.get("istop").equals("1")) {
//                queryWrapper.orderByDesc("t.top_time");
//            }
//        }

        //根据创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        //分页查询学期信息
        IPage<TestPage> athleteBOIPage = null;
        try {
            athleteBOIPage = testPageMapper.findPage(page, queryWrapper);
        } catch (Exception e) {
            //throw e;
        }
        return athleteBOIPage;
    }
}
