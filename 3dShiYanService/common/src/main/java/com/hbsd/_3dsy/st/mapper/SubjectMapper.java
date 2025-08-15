package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Subject;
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
public interface SubjectMapper extends BaseMapper<Subject> {

    IPage<Subject> findPage(IPage<Subject> page,@Param("ew") QueryWrapper<Subject> queryWrapper) throws Exception;
    List<Subject> getList(@Param("ew") QueryWrapper<Subject> queryWrapper) throws Exception;

}
