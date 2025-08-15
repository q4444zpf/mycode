package com.hbsd._3dsy.sys.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.sys.entity.Setting;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;


/**
 * 配置接口
 * @author Exrick
 */
@CacheConfig(cacheNames = "setting")
public interface SettingService extends IService<Setting> {

    /**
     * 通过id获取
     * @param id
     * @return
     */
    @Cacheable(key = "#id")
    Setting get(String id);
}