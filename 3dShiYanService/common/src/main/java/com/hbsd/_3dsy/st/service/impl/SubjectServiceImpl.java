package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.st.entity.Answer;
import com.hbsd._3dsy.st.entity.Option;
import com.hbsd._3dsy.st.entity.Subject;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.mapper.AnswerMapper;
import com.hbsd._3dsy.st.mapper.OptionMapper;
import com.hbsd._3dsy.st.mapper.SubjectMapper;
import com.hbsd._3dsy.st.service.ISubjectService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.sys.entity.User;
import org.apache.commons.lang.StringUtils;
import org.ini4j.OptionMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.lang.reflect.Field;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@Service
public class SubjectServiceImpl extends ServiceImpl<SubjectMapper, Subject> implements ISubjectService {

    @Resource
    SubjectMapper subjectMapper;

    @Autowired
    SecurityUtil securityUtil;

    @Autowired
    OptionMapper optionMapper;

    @Override
    public IPage<Subject> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Subject> page = new Page<Subject>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Subject> queryWrapper = new QueryWrapper<Subject>();

        // 当前用户所属机构ID
//        String organizationId = securityApi.getCurrentUser(accessToken).getData().getOrganizationId();
//        if (StrUtil.isNotBlank(organizationId)) {
//            queryWrapper.eq("t.organization_id", organizationId);
//        }
//
//        // 系统管理员可以根据机构ID查询
//        if (StrUtil.isNotBlank(searchVo.get("organizationId"))) {
//            queryWrapper.eq("t.organization_id", searchVo.get("organizationId"));
//        }

        //2、条件------------根据题目编号(subjectName)筛选条件
        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("subject_content", searchVo.get("name"));
        }
        if (StrUtil.isNotBlank(searchVo.get("state"))) {
            queryWrapper.like("state", searchVo.get("state"));
        }

        //筛选delete信息为 0 的
        queryWrapper.eq("deleted", 0);

        //根据创建时间排序
        queryWrapper.orderByDesc("create_time");

        //分页查询学期信息
        IPage<Subject> athleteBOIPage = null;
        try {
            athleteBOIPage = subjectMapper.selectPage(page, queryWrapper);
        } catch (Exception e) {
            throw e;
        }
        return athleteBOIPage;
    }

    @Override
    public List<Subject> getList(Subject subject, String accessToken) {
        //1、分页器对象


        //条件构造器对象
        QueryWrapper<Subject> queryWrapper = new QueryWrapper<Subject>();


        if (StrUtil.isNotBlank(subject.getOrgId())) {
            queryWrapper.eq("tm.org_id", subject.getOrgId());
        }
        if (StrUtil.isNotBlank(subject.getOrgYuanId())) {
            queryWrapper.eq("tm.org_yuan_id", subject.getOrgYuanId());
        }
        if (StrUtil.isNotBlank(subject.getOrgXiId())) {
            queryWrapper.eq("tm.org_xi_id", subject.getOrgXiId());
        }
        if (StrUtil.isNotBlank(subject.getClassId())) {
            queryWrapper.eq("tm.class_id", subject.getClassId());
        }
        if (StrUtil.isNotBlank(subject.getTermId())) {
            queryWrapper.eq("tm.term_id", subject.getTermId());
        }
        if (StrUtil.isNotBlank(subject.getCurrId())) {
            queryWrapper.eq("tm.curr_id", subject.getCurrId());
        }
        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);
//        if (StrUtil.isNotBlank(searchVo.get("istop"))) {
//            if (searchVo.get("istop").equals("1")) {
//                queryWrapper.orderByDesc("t.top_time");
//            }
//        }

        //根据创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        //分页查询学期信息
        List<Subject> athleteBOIPage = null;
        try {
            athleteBOIPage = subjectMapper.getList(queryWrapper);
        } catch (Exception e) {
            //throw e;
        }
        return athleteBOIPage;
    }


    @Override
    public String importExcel(List<Object> datas) {

        Date nowDate = new Date();

        User user = securityUtil.getCurrUser();

        String result = "";
        String tempShow = "";
        int rows = 1;

        try {
            for (Object bean : datas) {
                rows++;
                Subject subject = new Subject();
                for (Field f : bean.getClass().getDeclaredFields()) {
                    f.setAccessible(true);
                    if (f.getName().equals("subjectName")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中题目号为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            subject.setSubjectName(Integer.parseInt(tempShow));
                        }
                    }
                    // 题目内容
                    if (f.getName().equals("subjectContent")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中题目内容为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            subject.setSubjectContent(tempShow);
                        }
                    }


                    // 答案
                    if (f.getName().equals("answer")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中答案为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            subject.setAnswer(tempShow);
                        }
                    }


                    // 题型
                    if (f.getName().equals("type")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中题型为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            if (tempShow.equals("单选")) {
                                subject.setSubType(1);
                            } else if (tempShow.equals("多选")) {
                                subject.setSubType(2);
                            }
                        }
                    }


                    // 解析
                    if (f.getName().equals("analysis")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中解析为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            subject.setAnalysis(tempShow);
                        }
                    }

                    // 是否对学员开放
                    if (f.getName().equals("state")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中是否对学员开放为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            if (tempShow.equals("是")) {
                                subject.setState(1);
                            } else if (tempShow.equals("否")) {
                                subject.setState(0);
                            }
                        }
                    }

                    // 选项A
                    if (f.getName().equals("answerA")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中选项A为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            Option option = new Option();
                            option.setOptionItem(tempShow);
                            option.setOptionNo("A");
                            option.setSubjectId(subject.getId());
                            option.setCreateUser(user.getId());
                            option.setCreateTime(nowDate);
                            optionMapper.insert(option);
                        }
                    }

                    // 选项B
                    if (f.getName().equals("answerB")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中选项B为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            Option option = new Option();
                            option.setOptionItem(tempShow);
                            option.setOptionNo("B");
                            option.setSubjectId(subject.getId());
                            option.setCreateUser(user.getId());
                            option.setCreateTime(nowDate);
                            optionMapper.insert(option);
                        }
                    }


                    // 选项C
                    if (f.getName().equals("answerC")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中选项C为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            Option option = new Option();
                            option.setOptionItem(tempShow);
                            option.setOptionNo("C");
                            option.setSubjectId(subject.getId());
                            option.setCreateUser(user.getId());
                            option.setCreateTime(nowDate);
                            optionMapper.insert(option);
                        }
                    }

                    // 选项D
                    if (f.getName().equals("answerD")) {
                        if ("null".equals(f.get(bean)) || "".equals(f.get(bean)) || f.get(bean) == null) {
                            result += "第" + rows + "行中选项D为空。" + "<br />";
                            continue;
                        } else {
                            tempShow = f.get(bean).toString();
                            Option option = new Option();
                            option.setOptionItem(tempShow);
                            option.setOptionNo("D");
                            option.setSubjectId(subject.getId());
                            option.setCreateUser(user.getId());
                            option.setCreateTime(nowDate);
                            optionMapper.insert(option);
                        }
                    }

                }
                // 默认值
                subject.setCreateUser(user.getId());
                subject.setCreateTime(nowDate);
                this.save(subject);
            }
        } catch (Exception e) {
            result = "解析数据出错,请联系管理员";
            log.error("解析实体类出错" + e);
            e.printStackTrace();
        }
        return result;
    }
}
