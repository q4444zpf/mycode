package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Curriculum;
import com.hbsd._3dsy.st.entity.Examininfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface ExamininfoMapper extends BaseMapper<Examininfo> {
    IPage<Examininfo> findPage(IPage<Examininfo> page, @Param("ew") QueryWrapper<Examininfo> queryWrapper) throws Exception;

    IPage<Examininfo> FenXin(IPage<Examininfo> page, @Param("ew") QueryWrapper<Examininfo> queryWrapper) throws Exception;

    Examininfo manCount();

    Examininfo AchievementAnx();

    List<Examininfo> avgYear();
}
