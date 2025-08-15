package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Curriculum;
import com.hbsd._3dsy.st.mapper.CurriculumMapper;
import com.hbsd._3dsy.st.service.ICurriculumService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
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
public class CurriculumServiceImpl extends ServiceImpl<CurriculumMapper, Curriculum> implements ICurriculumService {

    @Resource
    CurriculumMapper curriculumMapper;

    @Override
    public IPage<Curriculum> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //分页器对象
        IPage<Curriculum> page = new Page<Curriculum>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long)pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Curriculum> queryWrapper = new QueryWrapper<Curriculum>();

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

        //条件------------根据currName课程名称筛选条件
        if(StrUtil.isNotBlank(searchVo.get("currName"))){
            queryWrapper.like("t.curr_name",searchVo.get("currname"));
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
        if (StrUtil.isNotBlank(searchVo.get("startDate")) && StrUtil.isNotBlank(searchVo.get("endDate"))) {
            Date start = DateUtil.parse(searchVo.get("startDate"));
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.between("t.create_time", start, DateUtil.endOfDay(end));
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date start = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.gt("t.create_time", start);
        } else if (StrUtil.isNotBlank(searchVo.get("startDate"))) {
            Date end = DateUtil.parse(searchVo.get("endDate"));
            queryWrapper.lt("t.create_time", end);
        }

        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);
//        if (StrUtil.isNotBlank(searchVo.get("istop"))) {
//            if (searchVo.get("istop").equals("1")) {
//                queryWrapper.orderByDesc("t.top_time");
//            }
//        }

        //通过创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        //分页查询课程信息
        IPage<Curriculum> athleteBOIPage = null;
        try {
            athleteBOIPage = curriculumMapper.findPage(page,queryWrapper);
        }catch (Exception e){

        }

        return athleteBOIPage;
    }
}
