package com.hbsd._3dsy.st.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.st.entity.Class;
import com.hbsd._3dsy.st.entity.Organization;
import com.hbsd._3dsy.st.entity.Student;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.st.entity.Term;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 学生信息表 服务类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
public interface IStudentService extends IService<Student> {

    /*
    分页查询全部学生管理信息
     */
    IPage<Student> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken);


    Student getStudentByUserName(String username);
}
