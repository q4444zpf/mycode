package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Experiment;
import com.hbsd._3dsy.st.entity.TeachMaterial;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface TeachMaterialMapper extends BaseMapper<TeachMaterial> {

    IPage<TeachMaterial> findPage(IPage<TeachMaterial> page,@Param("ew") QueryWrapper<TeachMaterial> queryWrapper)throws Exception;
    IPage<TeachMaterial> HuiZongPage(IPage<TeachMaterial> page,@Param("ew") QueryWrapper<TeachMaterial> queryWrapper)throws Exception;
    List<TeachMaterial> HuiZongs(@Param("ew") QueryWrapper<TeachMaterial> queryWrapper) throws Exception;

}
