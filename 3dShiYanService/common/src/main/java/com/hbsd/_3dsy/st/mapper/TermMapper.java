package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Term;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbsd._3dsy.sys.entity.Department;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface TermMapper extends BaseMapper<Term> {

    /*
    学期全部数据
     */
    IPage<Term> findPage(IPage<Term> page, @Param("ew")QueryWrapper<Term> queryWrapper) throws Exception;

}
