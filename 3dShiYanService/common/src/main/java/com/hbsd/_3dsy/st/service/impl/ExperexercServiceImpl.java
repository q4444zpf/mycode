package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Expercategory;
import com.hbsd._3dsy.st.entity.Experexerc;
import com.hbsd._3dsy.st.mapper.ExpercategoryMapper;
import com.hbsd._3dsy.st.mapper.ExperexercMapper;
import com.hbsd._3dsy.st.service.IExperexercService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang.StringUtils;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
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
public class ExperexercServiceImpl extends ServiceImpl<ExperexercMapper, Experexerc> implements IExperexercService {
    @Resource
    ExperexercMapper experexercMapper;

    @Override
    public IPage<Experexerc> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Experexerc> page = new Page<Experexerc>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Experexerc> queryWrapper = new QueryWrapper<Experexerc>();

        //2、条件------------根据实验类别名称(ecName)筛选条件
        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("s.realname", searchVo.get("name")).or().like("e.exper_name", searchVo.get("name"));
        }
        if (StrUtil.isNotBlank(searchVo.get("title"))) {
            queryWrapper.like("t.title", searchVo.get("title"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgId"))) {
            queryWrapper.eq("t.org_id", searchVo.get("orgId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("realname"))) {
            queryWrapper.like("s.realname", searchVo.get("realname"));
        }
        if (StrUtil.isNotBlank(searchVo.get("sno"))) {
            queryWrapper.like("s.sno", searchVo.get("sno"));
        }
        if (StrUtil.isNotBlank(searchVo.get("className"))) {
            queryWrapper.like("c.class_name", searchVo.get("className"));
        }
        if (StrUtil.isNotBlank(searchVo.get("createUser"))) {
            queryWrapper.eq("t.create_user", searchVo.get("createUser"));
        }
        if (StrUtil.isNotBlank(searchVo.get("startTime"))) {
            queryWrapper.ge("t.create_time", searchVo.get("startTime") + " 00:00:00");
        }
        if (StrUtil.isNotBlank(searchVo.get("endTime"))) {
            queryWrapper.le("t.create_time", searchVo.get("endTime") + " 23:59:59");
        }
        if (StrUtil.isNotBlank(searchVo.get("orgYuanId"))) {
            queryWrapper.eq("t.org_yuan_id", searchVo.get("orgYuanId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgXiId"))) {
            queryWrapper.eq("t.org_xi_id", searchVo.get("orgXiId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("classId"))) {
            queryWrapper.eq("t.class_id", searchVo.get("classId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("termId"))) {
            queryWrapper.eq("t.term_id", searchVo.get("termId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("currId"))) {
            queryWrapper.eq("e.curr_id", searchVo.get("currId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("isTest"))) {
            queryWrapper.eq("t.is_test", searchVo.get("isTest"));
        }
        if (StringUtils.isNotBlank(searchVo.get("currids"))) {
            if (searchVo.get("currids").contains(",")) {
                String[] tmp = searchVo.get("currids").split(",");
                queryWrapper.in("e.curr_id", tmp);
            }
        }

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

        //根据创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        //分页查询学期信息
        IPage<Experexerc> athleteBOIPage = null;
        try {
            athleteBOIPage = experexercMapper.findPage(page, queryWrapper);
        } catch (Exception e) {
            String ss = e.getMessage();
        }
        return athleteBOIPage;
    }

    @Override
    public IPage<Experexerc> HuiZongPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Experexerc> page = new Page<Experexerc>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Experexerc> queryWrapper = new QueryWrapper<Experexerc>();

        //2、条件------------根据实验类别名称(ecName)筛选条件
        if (StrUtil.isNotBlank(searchVo.get("title"))) {
            queryWrapper.like("t.title", searchVo.get("title"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgId"))) {
            queryWrapper.eq("t.org_id", searchVo.get("orgId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgYuanId"))) {
            queryWrapper.eq("t.org_yuan_id", searchVo.get("orgYuanId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgXiId"))) {
            queryWrapper.eq("t.org_xi_id", searchVo.get("orgXiId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("classId"))) {
            queryWrapper.eq("t.class_id", searchVo.get("classId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("termId"))) {
            queryWrapper.eq("t.term_id", searchVo.get("termId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("currId"))) {
            queryWrapper.eq("e.curr_id", searchVo.get("currId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("isTest"))) {
            queryWrapper.eq("t.is_test", searchVo.get("isTest"));
        }
        if (StringUtils.isNotBlank(searchVo.get("currids"))) {
            if (searchVo.get("currids").contains(",")) {
                String[] tmp = searchVo.get("currids").split(",");
                queryWrapper.in("e.curr_id", tmp);

            }

        }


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

        //根据创建时间排序
//        queryWrapper.orderByDesc("t.create_time");

        //分页查询学期信息
        IPage<Experexerc> athleteBOIPage = null;
        try {
            athleteBOIPage = experexercMapper.HuiZongPage(page, queryWrapper);
        } catch (Exception e) {
            String ss = e.getMessage();
        }
        return athleteBOIPage;
    }

    @Override
    public List<Experexerc> HuiZongs(Map<String, String> searchVo, String accessToken) {

        //条件构造器对象
        QueryWrapper<Experexerc> queryWrapper = new QueryWrapper<Experexerc>();
        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);

        //分页查询学期信息
        List<Experexerc> athleteBOIPage = null;
        try {
            athleteBOIPage = experexercMapper.HuiZongs(queryWrapper);
        } catch (Exception e) {
            String ss = e.getMessage();
        }
        return athleteBOIPage;
    }
    @Override
    public IPage<Experexerc> FenXin(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Experexerc> page = new Page<Experexerc>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Experexerc> queryWrapper = new QueryWrapper<Experexerc>();

        //2、条件------------根据实验类别名称(ecName)筛选条件
        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("s.realname", searchVo.get("name")).or().like("e.exper_name", searchVo.get("name"));
        }

        if (StrUtil.isNotBlank(searchVo.get("orgId"))) {
            queryWrapper.eq("s.pro_id", searchVo.get("orgId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("realname"))) {
            queryWrapper.like("s.realname", searchVo.get("realname"));
        }

        if (StrUtil.isNotBlank(searchVo.get("createUser"))) {
            queryWrapper.eq("t.create_user", searchVo.get("createUser"));
        }

        if (StrUtil.isNotBlank(searchVo.get("orgYuanId"))) {
            queryWrapper.eq("t.org_yuan_id", searchVo.get("orgYuanId"));
        }
        if (StrUtil.isNotBlank(searchVo.get("orgXiId"))) {
            queryWrapper.eq("t.org_xi_id", searchVo.get("orgXiId"));
        }

        if (StringUtils.isNotBlank(searchVo.get("currids"))) {
            if (searchVo.get("currids").contains(",")) {
                String[] tmp = searchVo.get("currids").split(",");
                queryWrapper.in("e.curr_id", tmp);
            }
        }


        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);
//        if (StrUtil.isNotBlank(searchVo.get("istop"))) {
//            if (searchVo.get("istop").equals("1")) {
//                queryWrapper.orderByDesc("t.top_time");
//            }
//        }



        //分页查询学期信息
        IPage<Experexerc> athleteBOIPage = null;
        try {
            athleteBOIPage = experexercMapper.FenXin(page, queryWrapper);
        } catch (Exception e) {
            String ss = e.getMessage();
        }
        return athleteBOIPage;
    }


}
