package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Experexerc;
import com.hbsd._3dsy.st.entity.Operationlog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 操作日志 Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2022-04-23
 */
public interface OperationlogMapper extends BaseMapper<Operationlog> {
    IPage<Operationlog> findPage(@Param("page") IPage<Operationlog> page, @Param("ew") QueryWrapper<Operationlog> queryWrapper)throws Exception;
}
