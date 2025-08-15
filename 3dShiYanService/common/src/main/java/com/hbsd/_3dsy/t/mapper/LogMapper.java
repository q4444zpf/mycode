package com.hbsd._3dsy.t.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.sys.vo.LogVo;
import com.hbsd._3dsy.t.entity.Log;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
public interface LogMapper extends BaseMapper<Log> {
    void deleteAll();

    void deletedThreeMonthMyLog();

    IPage<LogVo> findPage(IPage<LogVo> page,
                          @Param("ew") QueryWrapper<LogVo> queryWrapper)
            throws Exception;
}
