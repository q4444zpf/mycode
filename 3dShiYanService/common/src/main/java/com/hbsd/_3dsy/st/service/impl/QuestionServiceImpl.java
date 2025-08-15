package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Procourses;
import com.hbsd._3dsy.st.entity.Question;
import com.hbsd._3dsy.st.mapper.ProcoursesMapper;
import com.hbsd._3dsy.st.mapper.QuestionMapper;
import com.hbsd._3dsy.st.service.IQuestionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question> implements IQuestionService {
    @Resource
    QuestionMapper QuestionMapper;

    @Override
    public IPage<Question> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Question> page = new Page<Question>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long)pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Question> queryWrapper = new QueryWrapper<Question>();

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

        //2、条件 ---------------- 根据专业id刷选条件
        if(StrUtil.isNotBlank(searchVo.get("orgId"))){
            queryWrapper.like("t.orgId",searchVo.get("orgId"));
        }

        // 置顶
//        if (StrUtil.isNotBlank(searchVo.get("istop"))) {
//            queryWrapper.eq("t.is_top", searchVo.get("istop"));
//        }

        //文章类型
//        if (StrUtil.isNotBlank(searchVo.get("category"))) {
//            queryWrapper.eq("t.category", searchVo.get("category"));
//        }

        //发布时间
        if(StrUtil.isNotBlank(searchVo.get("startDate")) && StrUtil.isNotBlank(searchVo.get("endDate"))){
            Date start = DateUtil.parse(searchVo.get("startDate"));
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.between("t.create_time",start,DateUtil.endOfDay(end));
        }else if (StrUtil.isNotBlank(searchVo.get("startDate"))){
            Date start = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.gt("t.create_time",start);
        }else if(StrUtil.isNotBlank(searchVo.get("startDate"))){
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.lt("t_create_time",end);
        }

        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted",0);

        queryWrapper.orderByDesc("t.create_time");

        //分页查询专业课程信息
        IPage<Question> athleteBOIPage = null;
        try{
            athleteBOIPage = QuestionMapper.findPage(page,queryWrapper);
        }catch (Exception e){

        }
        return athleteBOIPage;
    }

    @Override
    public List<Question> findOption(QueryWrapper<Question> wrapper) {
        return QuestionMapper.findOption(wrapper);
    }

    @Override
    public void removeByTestId(String id) {
        QuestionMapper.removeByTestId(id);
    }

}
