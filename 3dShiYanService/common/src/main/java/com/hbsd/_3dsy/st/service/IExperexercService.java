package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Expercategory;
import com.hbsd._3dsy.st.entity.Experexerc;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface IExperexercService extends IService<Experexerc> {
    IPage<Experexerc> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);
    IPage<Experexerc> HuiZongPage(Map<String, String> searchVo, Pageable pageable, String accessToken);
    List<Experexerc> HuiZongs(Map<String, String> searchVo, String accessToken);
    IPage<Experexerc> FenXin(Map<String, String> searchVo, Pageable pageable, String accessToken);

}
