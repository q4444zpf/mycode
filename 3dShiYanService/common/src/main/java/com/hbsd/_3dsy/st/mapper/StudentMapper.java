package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;

import com.hbsd._3dsy.st.entity.Student;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 学生信息表 Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface StudentMapper extends BaseMapper<Student> {

    IPage<Student> findPage(IPage<Student> page, @Param("ew") QueryWrapper<Student> queryWrapper) throws Exception;
    List<Student> findList( @Param("ew") QueryWrapper<Student> queryWrapper) throws Exception;

}
