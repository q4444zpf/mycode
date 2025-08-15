package com.hbsd._3dsy.t.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.t.entity.Log;
import com.hbsd._3dsy.t.mapper.LogMapper;
import com.hbsd._3dsy.t.service.ILogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@Service
public class LogServiceImpl extends ServiceImpl<LogMapper, Log> implements ILogService {
    @Autowired
    private LogMapper logMapper;


    @Override
    public IPage<Log> findByConfition(Integer type, String key, SearchVo searchVo, Pageable pageable) {

//        return logDao.findAll(new Specification<Log>() {
//            @Nullable
//            @Override
//            public Predicate toPredicate(Root<Log> root, CriteriaQuery<?> cq, CriteriaBuilder cb) {
//
//                Path<String> nameField = root.get("name");
//                Path<String> requestUrlField = root.get("requestUrl");
//                Path<String> requestTypeField = root.get("requestType");
//                Path<String> requestParamField = root.get("requestParam");
//                Path<String> usernameField = root.get("username");
//                Path<String> ipField = root.get("ip");
//                Path<String> ipInfoField = root.get("ipInfo");
//                Path<Integer> logTypeField = root.get("logType");
//                Path<Date> createTimeField=root.get("createTime");
//
//                List<Predicate> list = new ArrayList<Predicate>();
//
//                //类型
//                if(type!=null){
//                    list.add(cb.equal(logTypeField, type));
//                }
//
//                //模糊搜素
//                if(StrUtil.isNotBlank(key)){
//                    Predicate p1 = cb.like(requestUrlField,'%'+key+'%');
//                    Predicate p2 = cb.like(requestTypeField,'%'+key+'%');
//                    Predicate p3 = cb.like(requestParamField,'%'+key+'%');
//                    Predicate p4 = cb.like(usernameField,'%'+key+'%');
//                    Predicate p5 = cb.like(ipField,'%'+key+'%');
//                    Predicate p6 = cb.like(ipInfoField,'%'+key+'%');
//                    Predicate p7 = cb.like(nameField,'%'+key+'%');
//                    list.add(cb.or(p1,p2,p3,p4,p5,p6, p7));
//                }
//
//                //创建时间
//                if(StrUtil.isNotBlank(searchVo.getStartDate())&&StrUtil.isNotBlank(searchVo.getEndDate())){
//                    Date start = DateUtil.parse(searchVo.getStartDate());
//                    Date end = DateUtil.parse(searchVo.getEndDate());
//                    list.add(cb.between(createTimeField, start, DateUtil.endOfDay(end)));
//                }
//
//                Predicate[] arr = new Predicate[list.size()];
//                cq.where(list.toArray(arr));
//                return null;
//            }
//        }, pageable);
        //分页器对象
        IPage<Log> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        QueryWrapper<Log> queryWrapper = new QueryWrapper<>();
        if (StrUtil.isNotBlank(key)) {
            queryWrapper.nested(i -> i.like("name", key)
                    .or().like("requestType", key)
                    .or().like("requestParam", key)
                    .or().like("username", key)
                    .or().like("ip", key)
                    .or().like("ipInfo", key)
                    .or().like("logType", key)
                    .or().like("requestUrl", key)
            );
        }
        if (StrUtil.isNotBlank(searchVo.getStartDate()) && StrUtil.isNotBlank(searchVo.getEndDate())) {
            Date start = DateUtil.parse(searchVo.getStartDate());
            Date end = DateUtil.parse(searchVo.getEndDate());
            queryWrapper.between("createTime", start, end);
        }

        IPage<Log> athleteBOIPage = null;
        try {
            athleteBOIPage = logMapper.selectPage(page, queryWrapper);
        } catch (Exception ex) {
            throw ex;
        }
        return athleteBOIPage;
    }

    @Override
    public void deleteAll() {
        logMapper.deleteAll();
    }

    @Override
    public void deletedThreeMonthMyLog() {
        logMapper.deletedThreeMonthMyLog();
    }

    @Override
    public IPage<Log> findPage(SearchVo searchVo, Pageable pageable) {

        // 1. 分页器对象 ----------
        IPage<Log> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>();

        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());
        //条件构造器对象
        QueryWrapper<Log> queryWrapper = new QueryWrapper<Log>();

        // 2. 条件-----------------
        if (StrUtil.isNotBlank(searchVo.getTitle())) {
            queryWrapper.like("t.sbmc", searchVo.getTitle());
        }
        if (StrUtil.isNotBlank(searchVo.getDepartment())) {
            queryWrapper.eq("c.id", searchVo.getDepartment());
        }
        if (StrUtil.isNotBlank(searchVo.getName())) {
            queryWrapper.eq("tp.xm", searchVo.getName());
        }

        IPage<Log> athleteBOIPage = null;
        try {
            athleteBOIPage = logMapper.selectPage(page, queryWrapper);
        } catch (Exception e) {
            //            throw e;
        }
        return athleteBOIPage;
    }

}
