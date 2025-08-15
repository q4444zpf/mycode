package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.st.entity.Experexerc;
import com.hbsd._3dsy.st.entity.ExperexercChildAnsw;
import org.springframework.data.domain.Pageable;

import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2023-12-19
 */
public interface IExperexercChildAnswService extends IService<ExperexercChildAnsw> {
    IPage<ExperexercChildAnsw> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);
}
