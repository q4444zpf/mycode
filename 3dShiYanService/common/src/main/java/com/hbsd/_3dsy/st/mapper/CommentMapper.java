package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.entity.Comment;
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
public interface CommentMapper extends BaseMapper<Comment> {

    IPage<Comment> findPage(IPage<Comment> page, @Param("ew")QueryWrapper<Comment> queryWrapper)throws Exception;;
    List<Comment> getList(@Param("ew")QueryWrapper<Comment> queryWrapper)throws Exception;;
}
