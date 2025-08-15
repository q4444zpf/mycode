package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Chapter;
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
public interface IChapterService extends IService<Chapter> {

    //查询全部章节信息
    IPage<Chapter> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);

    //查询全部章节信息，返回list集合
    List<Chapter> getList(Map<String, String> searchVO, String accessToken);
}
