package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Experexerc;
import com.hbsd._3dsy.st.entity.ExperexercChildAnsw;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2023-12-19
 */
public interface ExperexercChildAnswMapper extends BaseMapper<ExperexercChildAnsw> {

    /**
     * @param page
     * @param queryWrapper
     * @return
     * @throws Exception
     */
    IPage<ExperexercChildAnsw> findPage(IPage<ExperexercChildAnsw> page, @Param("ew") QueryWrapper<ExperexercChildAnsw> queryWrapper)throws Exception;
}
