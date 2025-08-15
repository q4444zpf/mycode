package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Procourses;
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
public interface IProcoursesService extends IService<Procourses> {

    //查询全部专业课程信息
    IPage<Procourses> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);
    IPage<Procourses> HuiZongPage(Map<String, String> searchVo, Pageable pageable, String accessToken);
    List<Procourses> HuiZongs(Map<String, String> searchVo, String accessToken);
}
