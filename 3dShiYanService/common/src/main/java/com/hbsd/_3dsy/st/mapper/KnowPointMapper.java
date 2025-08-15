package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.KnowPoint;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface KnowPointMapper extends BaseMapper<KnowPoint> {

    IPage<KnowPoint> findPage(IPage<KnowPoint> page,@Param("ew") QueryWrapper<KnowPoint> queryWrapper)throws Exception;
    IPage<KnowPoint> findStudentPage(IPage<KnowPoint> page,@Param("ew") QueryWrapper<KnowPoint> queryWrapper)throws Exception;
   }
