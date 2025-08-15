package com.hbsd._3dsy.t.service;

import com.baomidou.mybatisplus.core.metadata.IPage;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.t.entity.Log;
import org.springframework.data.domain.Pageable;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
public interface ILogService extends IService<Log> {
    /**
     * 分页搜索获取日志
     * @param type
     * @param key
     * @param searchVo
     * @param pageable
     * @return
     */
    IPage<Log> findByConfition(Integer type, String key, SearchVo searchVo, Pageable pageable);

    /**
     * 删除所有
     */
    void deleteAll();

    void deletedThreeMonthMyLog();


    IPage<Log> findPage(SearchVo searchVo, Pageable pageable);
}
