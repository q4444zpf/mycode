package com.hbsd._3dsy.st.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Procourses;
import com.hbsd._3dsy.st.entity.Question;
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
public interface QuestionMapper extends BaseMapper<Question> {
    IPage<Question> findPage(IPage<Question> page, @Param("ew")QueryWrapper<Question> queryWrapper)throws Exception;

    List<Question> findOption(@Param("ew")QueryWrapper<Question> queryWrapper);

    void removeByTestId(String id);
}
