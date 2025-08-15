package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.entity.Unit;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author jddkz
 * @since 2024-04-28
 */
public interface UnitMapper extends BaseMapper<Unit> {
    IPage<Unit> findPage(IPage<Unit> page, @Param("ew")QueryWrapper<Unit> queryWrapper)throws Exception;;
}
