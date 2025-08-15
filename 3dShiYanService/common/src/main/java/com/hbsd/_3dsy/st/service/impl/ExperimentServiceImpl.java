package com.hbsd._3dsy.st.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hbsd._3dsy.common.config.OnLineConfig;
import com.hbsd._3dsy.common.utils.HttpUtils;
import com.hbsd._3dsy.common.utils.ZipFileUtil;
import com.hbsd._3dsy.st.entity.Experiment;
import com.hbsd._3dsy.st.mapper.ExperimentMapper;
import com.hbsd._3dsy.st.service.IExperimentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.*;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zpf
 * @since 2021-07-19
 */
@Service
public class ExperimentServiceImpl extends ServiceImpl<ExperimentMapper, Experiment> implements IExperimentService {

    @Resource
    ExperimentMapper experimentMapper;
    @Resource
    OnLineConfig onLineConfig;
    @Autowired
    ZipFileUtil zipFileUtil;

    @Override
    public IPage<Experiment> findPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Experiment> page = new Page<Experiment>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Experiment> queryWrapper = new QueryWrapper<Experiment>();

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

        // 2. 条件-----------------根据实验名称(experName)筛选条件

        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("t.exper_Name", searchVo.get("name"));
        }
        if(StrUtil.isNotBlank(searchVo.get("id"))){
            queryWrapper.eq("t.id",searchVo.get("id"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgId"))){
            queryWrapper.eq("t.org_id",searchVo.get("orgId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgYuanId"))){
            queryWrapper.eq("t.org_yuan_id",searchVo.get("orgYuanId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgXiId"))){
            queryWrapper.eq("t.org_xi_id",searchVo.get("orgXiId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("classId"))){
            queryWrapper.eq("t.class_id",searchVo.get("classId"));
        }

        if(StrUtil.isNotBlank(searchVo.get("currId"))){
            queryWrapper.eq("t.curr_id",searchVo.get("currId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("isRecommend"))){
            queryWrapper.eq("t.is_recommend",searchVo.get("isRecommend"));
        }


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
        //根据创建时间来进行排序
        if(StringUtils.isBlank(searchVo.get("dorder")))
        queryWrapper.orderByDesc("t.create_time");
        else if(searchVo.get("dorder").equals("2"))
            queryWrapper.orderByDesc("t.score");
        else if(searchVo.get("dorder").equals("3"))
            queryWrapper.orderByDesc("a.dzcount");
        else if(searchVo.get("dorder").equals("4"))
            queryWrapper.orderByDesc("b.sccount");

        //分页查询实验管理信息
        IPage<Experiment> athleteBOIPage = null;

        try {
            athleteBOIPage = experimentMapper.findPage(page, queryWrapper);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return athleteBOIPage;
    }

    @Override
    public IPage<Experiment> HuiZongPage(Map<String, String> searchVo, Pageable pageable, String accessToken) {
        //1、分页器对象
        IPage<Experiment> page = new Page<Experiment>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<Experiment> queryWrapper = new QueryWrapper<Experiment>();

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

        // 2. 条件-----------------根据实验名称(experName)筛选条件

        if (StrUtil.isNotBlank(searchVo.get("name"))) {
            queryWrapper.like("t.exper_Name", searchVo.get("name"));
        }
        if(StrUtil.isNotBlank(searchVo.get("id"))){
            queryWrapper.eq("t.id",searchVo.get("id"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgId"))){
            queryWrapper.eq("t.org_id",searchVo.get("orgId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgYuanId"))){
            queryWrapper.eq("t.org_yuan_id",searchVo.get("orgYuanId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("orgXiId"))){
            queryWrapper.eq("t.org_xi_id",searchVo.get("orgXiId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("classId"))){
            queryWrapper.eq("t.class_id",searchVo.get("classId"));
        }

        if(StrUtil.isNotBlank(searchVo.get("currId"))){
            queryWrapper.eq("t.curr_id",searchVo.get("currId"));
        }
        if(StrUtil.isNotBlank(searchVo.get("isRecommend"))){
            queryWrapper.eq("t.is_recommend",searchVo.get("isRecommend"));
        }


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


        //分页查询实验管理信息
        IPage<Experiment> athleteBOIPage = null;

        try {
            athleteBOIPage = experimentMapper.HuiZongPage(page, queryWrapper);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return athleteBOIPage;
    }
    @Override
    public List<Experiment> HuiZongs(Map<String, String> searchVo, String accessToken) {
        //1、分页器对象

        //条件构造器对象
        QueryWrapper<Experiment> queryWrapper = new QueryWrapper<Experiment>();
       //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);
        //分页查询实验管理信息
        List<Experiment> athleteBOIPage = null;

        try {
            athleteBOIPage = experimentMapper.HuiZongs( queryWrapper);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return athleteBOIPage;
    }
    @Override
    public List<Experiment> yHuiZongs(Map<String, String> searchVo, String accessToken) {
        //1、分页器对象

        //条件构造器对象
        QueryWrapper<Experiment> queryWrapper = new QueryWrapper<Experiment>();
        //筛选delete信息为 0 的
        queryWrapper.eq("t.deleted", 0);
        //分页查询实验管理信息
        List<Experiment> athleteBOIPage = null;

        try {
            athleteBOIPage = experimentMapper.yHuiZongs( queryWrapper);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return athleteBOIPage;
    }
    @Override
    public String inportReviewExcel(MultipartFile file, HttpServletRequest request) {
        try {
            String filename = file.getOriginalFilename();
            File[] files = zipFileUtil.resolveCompressUploadFile(request, file, onLineConfig.getShiYanPath());
            System.out.println(files);
             return "ok";
        } catch (Exception ex) {
            System.out.println(ex);
            return "导入错误，清重新导入";
        }

    }

    public String downzip(String dowUrl, HttpServletRequest request) throws Exception {
        //下载
        String strurl=dowUrl.substring(dowUrl.lastIndexOf("\\")+1);
        HttpUtils.download(dowUrl,onLineConfig.getZipUpFileUrl()+strurl);

        //解压
        File file=new File(onLineConfig.getZipUpFileUrl()+strurl);
        FileInputStream input = new FileInputStream(onLineConfig.getZipUpFileUrl()+strurl);
        MultipartFile multipartFile = new MockMultipartFile("file",
                file.getName(), "text/plain", input);
        File[] files = zipFileUtil.resolveCompressUploadFile(request, multipartFile, onLineConfig.getZipUpFileUrl());
        try {
            System.out.println(files);
            return "ok";
        } catch (Exception ex) {
            System.out.println(ex);
            return "导入错误，清重新导入";
        }

    }
}
