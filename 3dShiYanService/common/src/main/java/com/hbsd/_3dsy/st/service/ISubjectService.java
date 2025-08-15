package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Subject;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.st.entity.Term;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface ISubjectService extends IService<Subject> {

    //查询全部习题(题目)信息
    IPage<Subject> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);

    List<Subject> getList(Subject subject, String accessToken) throws Exception;

    String importExcel(List<Object> datas);
}
