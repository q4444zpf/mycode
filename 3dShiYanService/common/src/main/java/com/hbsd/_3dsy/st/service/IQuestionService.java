package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Procourses;
import com.hbsd._3dsy.st.entity.Question;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface IQuestionService extends IService<Question> {

    IPage<Question> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);

    List<Question> findOption(QueryWrapper<Question> wrapper);

    void removeByTestId(String id);

}
