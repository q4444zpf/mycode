package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.ErrorSubject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbsd._3dsy.st.entity.Examininfo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author jddkz
 * @since 2024-04-02
 */
public interface ErrorSubjectMapper extends BaseMapper<ErrorSubject> {
    IPage<ErrorSubject> findPage(IPage<ErrorSubject> page, @Param("ew") QueryWrapper<ErrorSubject> queryWrapper) throws Exception;

    ErrorSubject findById(@Param("ew") QueryWrapper<ErrorSubject> queryWrapper) ;
}
