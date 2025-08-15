package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.AchievementPro;
import com.hbsd._3dsy.st.entity.Term;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.data.domain.Pageable;

import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface ITermService extends IService<Term> {

    //查询全部学期信息
    IPage<Term> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);



}
