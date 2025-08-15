package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.vo.PageVo;
import com.hbsd._3dsy.st.entity.Operationlog;
import com.hbsd._3dsy.st.mapper.OperationlogMapper;
import com.hbsd._3dsy.st.service.IOperationlogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Map;

/**
 * <p>
 * 操作日志 服务实现类
 * </p>
 *
 * @author zpf
 * @since 2022-04-23
 */
@Service
public class OperationlogServiceImpl extends ServiceImpl<OperationlogMapper, Operationlog> implements IOperationlogService {

    @Resource
OperationlogMapper operationlogMapper;

    @Override
    public IPage<Operationlog> findPage(Map<String, String> searchVo, PageVo pageVo) {

        //分页器对象
        IPage<Operationlog> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>();
        page.setSize(pageVo.getPageSize());
        page.setCurrent((long) pageVo.getPageNumber());

        //条件构造器对象
        QueryWrapper<Operationlog> queryWrapper = new QueryWrapper<>();
        // -------------------------------------------------------------------------------------------------


        if (StringUtils.isNotBlank(searchVo.get("type"))) {
            queryWrapper.eq("t.type", searchVo.get("type"));
        }

        if (StrUtil.isNotBlank(searchVo.get("startTime")) && StrUtil.isNotBlank(searchVo.get("endTime"))) {
            Date start = DateUtil.parse(searchVo.get("startTime"));
            Date end = DateUtil.parse(searchVo.get("endTime"));
            queryWrapper.between("t.create_time", start, DateUtil.endOfDay(end));
        } else if (StrUtil.isNotBlank(searchVo.get("startTime"))) {
            Date start = DateUtil.parse(searchVo.get("startTime"));
            queryWrapper.gt("t.create_time", start);
        } else if (StrUtil.isNotBlank(searchVo.get("endTime"))) {
            Date end = DateUtil.parse(searchVo.get("endTime"));
            queryWrapper.lt("t.create_time", end);
        }
        // -------------------------------------------------------------------------------------------------
        queryWrapper.eq("t.deleted", 0);
        queryWrapper.orderByDesc("t.create_time");

        IPage<Operationlog> athleteBOIPage = null;
        try {
            athleteBOIPage = operationlogMapper.findPage(page, queryWrapper);
        } catch (Exception e) {

        }
        return athleteBOIPage;
    }


//    @Override
//    public Operationlog getDtailById(String sid) {
//        return operationlogMapper.getDtailById(sid);
//    }
}
