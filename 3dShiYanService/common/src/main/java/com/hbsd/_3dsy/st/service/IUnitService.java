package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.entity.Unit;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.data.domain.Pageable;

import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author jddkz
 * @since 2024-04-28
 */
public interface IUnitService extends IService<Unit> {
    IPage<Unit> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);
}
