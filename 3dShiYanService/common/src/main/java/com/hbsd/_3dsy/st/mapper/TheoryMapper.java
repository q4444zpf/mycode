package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Theory;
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
public interface TheoryMapper extends BaseMapper<Theory> {

    IPage<Theory> findPage(IPage<Theory> page,@Param("ew") QueryWrapper<Theory> queryWrapper)throws Exception;
    List<Theory> findList(@Param("ew") QueryWrapper<Theory> queryWrapper)throws Exception;
}
