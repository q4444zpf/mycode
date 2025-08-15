package com.hbsd._3dsy.sys.service.impl.mybatis;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.sys.entity.User;
import com.hbsd._3dsy.sys.mapper.UserMapper;
import com.hbsd._3dsy.sys.service.mybatis.IUserService;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class IUserServiceImpl
        extends ServiceImpl<UserMapper, User>
        implements IUserService {

    @Resource
    private UserMapper userMapper;

    @Resource
    SecurityUtil securityUtil;

    @Override
    public IPage<User> findPage(SearchVo searchVo, Pageable pageable) {

        //分页器对象
        IPage<User> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<User>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<User> queryWrapper = new QueryWrapper<User>();

        //入参
        // 用户名
        if (StrUtil.isNotBlank(searchVo.getName())) {
            queryWrapper.like("su.name", searchVo.getName());
        }

        // 登陆账号
        if (StrUtil.isNotBlank(searchVo.getUsername())) {
            queryWrapper.like("su.user_name", searchVo.getUsername());
        }

        if (StrUtil.isNotBlank(searchVo.getTitle())) {
            queryWrapper.like("su.user_name", searchVo.getTitle());
        }

        // 用户类型
        if (StrUtil.isNotBlank(searchVo.getType())) {
            queryWrapper.eq("su.user_type", searchVo.getType());
        }

        // 用户状态
        if (searchVo.getState() != null && searchVo.getState() != -1) {
            queryWrapper.eq("su.status", searchVo.getState());
        }
        if (StrUtil.isNotBlank(searchVo.getRole() )) {
            queryWrapper.eq("sur.role_id", searchVo.getRole());
        }
        //创建时间
        if (StrUtil.isNotBlank(searchVo.getStartDate()) && StrUtil.isNotBlank(searchVo.getEndDate())) {
            Date start = DateUtil.parse(searchVo.getStartDate());
            Date end = DateUtil.parse(searchVo.getEndDate());
            queryWrapper.between("su.create_time", start, DateUtil.endOfDay(end));
        } else if (StrUtil.isNotBlank(searchVo.getStartDate())) {
            Date start = DateUtil.parse(searchVo.getStartDate());
            queryWrapper.gt("su.create_time", start);
        } else if (StrUtil.isNotBlank(searchVo.getEndDate())) {
            Date end = DateUtil.parse(searchVo.getEndDate());
            queryWrapper.lt("su.create_time", end);
        }

        queryWrapper.eq("su.deleted", 0);

        queryWrapper.orderByDesc("su.create_time");

        IPage<User> athleteBOIPage = null;
        try {
            athleteBOIPage = userMapper.findPage(page, queryWrapper);
        } catch (Exception e) {
            throw e;
        }
        return athleteBOIPage;
    }



    @Override
    public IPage<User> HuiZongPage(Map<String, String> searchVo, Pageable initPage) {

        IPage<User> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<User>();
        page.setSize(initPage.getPageSize());
        page.setCurrent((long) initPage.getPageNumber());

        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        if(StrUtil.isNotBlank(searchVo.get("orgId"))){
            userQueryWrapper.eq("t.pro_id",searchVo.get("orgId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgYuanId"))){
            userQueryWrapper.eq("t.org_yuan_id",searchVo.get("orgYuanId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgXiId"))){
            userQueryWrapper.eq("t.org_xi_id",searchVo.get("orgXiId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("classId"))){
            userQueryWrapper.eq("t.class_id",searchVo.get("classId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("termId"))){
            userQueryWrapper.eq("t.term_id",searchVo.get("termId"));
        }

        userQueryWrapper.eq("t.deleted", 0);

        try {
            page = userMapper.findHuiZongPage(page, userQueryWrapper);
        } catch (Exception e) {
            throw e;
        }
        return page;
    }
    @Override
    public List<User> HuiZongs(Map<String, String> searchVo) {
        List<User>  page =null;
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("t.deleted", 0);

        try {
          page = userMapper.HuiZongs(userQueryWrapper);
        } catch (Exception e) {
            throw e;
        }
        return page;
    }
    @Override
    public List<String> findUserByRole(String name1, String name2) {
        return userMapper.findUserByRole(name1, name2);
    }
}