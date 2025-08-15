package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.st.entity.Chapter;
import com.hbsd._3dsy.st.entity.Term;
import com.hbsd._3dsy.st.mapper.ChapterMapper;
import com.hbsd._3dsy.st.service.IChapterService;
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
public class ChapterServiceImpl extends ServiceImpl<ChapterMapper, Chapter> implements IChapterService {

    @Resource
    ChapterMapper chapterMapper;

    @Override
    public IPage<Chapter> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //分页器对象
        IPage<Chapter> page = new Page<Chapter>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Chapter> queryWrapper = new QueryWrapper<Chapter>();

        // 2. 条件-----------------根据章节名称筛选条件

        if(StrUtil.isNotBlank(searchVo.get("name"))){
            queryWrapper.like("t.chapter_name",searchVo.get("name"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgId"))){
            queryWrapper.eq("tm.org_id",searchVo.get("orgId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgYuanId"))){
            queryWrapper.eq("tm.org_yuan_id",searchVo.get("orgYuanId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgXiId"))){
            queryWrapper.eq("tm.org_xi_id",searchVo.get("orgXiId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("classId"))){
            queryWrapper.eq("tm.class_id",searchVo.get("classId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("termId"))){
            queryWrapper.eq("tm.term_id",searchVo.get("termId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("currId"))){
            queryWrapper.eq("tm.curr_id",searchVo.get("currId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("tmId"))){
            queryWrapper.eq("t.tm_id",searchVo.get("tmId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("state"))){
            queryWrapper.eq("t.state",searchVo.get("state"));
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

        //根据创建时间排序
        queryWrapper.orderByDesc("t.create_time");

        //分页查询章节信息
        IPage<Chapter> athleteBOIPage = null;
        try {
            athleteBOIPage = chapterMapper.findPage(page, queryWrapper);
        }
        catch (Exception e) {
            String ss=e.getMessage();
        }
        return athleteBOIPage;
    }

    @Override
    public List<Chapter> getList(Map<String, String> searchVO, String accessToken){
        QueryWrapper<Chapter> queryWrapper = new QueryWrapper<Chapter>();
        queryWrapper.eq("deleted","0");
        List<Chapter> list = chapterMapper.getList(queryWrapper);
        return list;
    }
}
