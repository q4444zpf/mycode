package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Theory;
import com.hbsd._3dsy.st.entity.TheoryStudy;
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
public interface TheoryStudyMapper extends BaseMapper<TheoryStudy> {
    IPage<TheoryStudy> findPage(IPage<TheoryStudy> page, @Param("ew") QueryWrapper<TheoryStudy> queryWrapper)throws Exception;
}
