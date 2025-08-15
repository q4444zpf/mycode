package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.st.entity.Curriculum;
import com.hbsd._3dsy.st.entity.ErrorSubject;
import com.hbsd._3dsy.st.mapper.ErrorSubjectMapper;
import com.hbsd._3dsy.st.service.IErrorSubjectService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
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
 * @author jddkz
 * @since 2024-04-02
 */
@Service
public class ErrorSubjectServiceImpl extends ServiceImpl<ErrorSubjectMapper, ErrorSubject> implements IErrorSubjectService {

    @Resource
    ErrorSubjectMapper errorSubjectMapper;

    @Autowired
    SecurityUtil securityUtil;

    @Override
    public IPage<ErrorSubject> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //分页器对象
        IPage<ErrorSubject> page = new Page<ErrorSubject>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<ErrorSubject> queryWrapper = new QueryWrapper<ErrorSubject>();

        //通过创建时间排序
        queryWrapper.orderByDesc("e.create_time");

        queryWrapper.eq("e.deleted", 0);

        //添加创建人

        if(StrUtil.isNotBlank(searchVo.get("userId"))){
            queryWrapper.eq("e.create_user", searchVo.get("userId"));
        }

        //分页查询课程信息
        IPage<ErrorSubject> athleteBOIPage = null;
        try {
            athleteBOIPage = errorSubjectMapper.findPage(page, queryWrapper);
        } catch (Exception e) {

        }

        return athleteBOIPage;
    }

    public ErrorSubject findById(String id) {

        //条件构造器对象
        QueryWrapper<ErrorSubject> queryWrapper = new QueryWrapper<ErrorSubject>();

        queryWrapper.eq("e.id", id);

        //添加创建人
        String userId = "";
        if (securityUtil.getCurrUser() != null) {
            userId = securityUtil.getCurrUser().getId();
        }
        queryWrapper.eq("e.create_user", userId);

        //分页查询课程信息
        ErrorSubject athleteBOIPage = null;
        try {
            athleteBOIPage = errorSubjectMapper.findById(queryWrapper);
        } catch (Exception e) {

        }

        return athleteBOIPage;
    }
}
