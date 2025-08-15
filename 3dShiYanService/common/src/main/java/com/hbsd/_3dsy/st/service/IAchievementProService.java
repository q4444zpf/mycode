package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.AchievementPro;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */

public interface IAchievementProService extends IService<AchievementPro> {

    IPage<AchievementPro> findPage(Map<String, String> searchVo, Pageable initPage, String accessToken);

//    AchievementPro getDetailById(String id);
}
