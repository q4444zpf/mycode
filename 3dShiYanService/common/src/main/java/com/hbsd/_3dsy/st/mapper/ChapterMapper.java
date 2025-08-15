package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Chapter;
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
public interface ChapterMapper extends BaseMapper<Chapter> {

    IPage<Chapter> findPage(IPage<Chapter> page, @Param("ew") QueryWrapper<Chapter> queryWrapper)throws Exception;

    /*
    查询全部章节列表，返回值为list
     */
    List<Chapter> getList(@Param("ew") QueryWrapper<Chapter> queryWrapper);
}
