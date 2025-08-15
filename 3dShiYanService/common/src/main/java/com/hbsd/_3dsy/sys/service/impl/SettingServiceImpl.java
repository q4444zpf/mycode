package com.hbsd._3dsy.sys.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.sys.entity.Setting;
import com.hbsd._3dsy.sys.mapper.SettingMapper;
import com.hbsd._3dsy.sys.service.SettingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 配置接口实现
 * @author Exrick
 */
@Slf4j
@Service
@Transactional
public class SettingServiceImpl extends ServiceImpl<SettingMapper, Setting> implements SettingService {

    @Autowired
    private SettingMapper settingMapper;

    @Override
    public Setting get(String id) {
        return settingMapper.selectById(id);
    }
}