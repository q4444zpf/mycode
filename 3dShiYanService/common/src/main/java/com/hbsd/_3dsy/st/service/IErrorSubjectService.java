package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Comment;
import com.hbsd._3dsy.st.entity.ErrorSubject;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.data.domain.Pageable;

import java.util.Map;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author jddkz
 * @since 2024-04-02
 */
public interface IErrorSubjectService extends IService<ErrorSubject> {
    IPage<ErrorSubject> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);

    ErrorSubject findById(String id);
}
