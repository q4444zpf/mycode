package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Procourses;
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
public interface ProcoursesMapper extends BaseMapper<Procourses> {


    //分页查询全部专业课程信息
    IPage<Procourses> findPage(IPage<Procourses> page, @Param("ew")QueryWrapper<Procourses> queryWrapper)throws Exception;
    IPage<Procourses> HuiZongPage(IPage<Procourses> page, @Param("ew")QueryWrapper<Procourses> queryWrapper)throws Exception;
    List<Procourses> HuiZongs(@Param("ew")QueryWrapper<Procourses> queryWrapper)throws Exception;
}
