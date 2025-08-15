package com.hbsd._3dsy.t.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.common.vo.SearchVo;

import com.hbsd._3dsy.t.entity.File;
import com.hbsd._3dsy.t.mapper.FileMapper;
import com.hbsd._3dsy.t.service.IFileService;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hbsd._3dsy.t.vo.FileVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, File> implements IFileService {
    @Resource
    private FileMapper fileMapper; //fileMapper

    @Autowired
    private SecurityUtil securityUtil;

    @Override
    public IPage<FileVo> findPage(SearchVo searchVo, Pageable pageable) {

        //分页器对象
        //分页器对象
        IPage<FileVo> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        //条件构造器对象
        QueryWrapper<FileVo> queryWrapper = new QueryWrapper<>();


        // 文件名称
        if (StrUtil.isNotBlank(searchVo.getName())) {
            queryWrapper.like("fi.name", searchVo.getName());
        }

        //文件夹id
        if (StrUtil.isNotBlank(searchVo.getId())) {
            queryWrapper.eq("fi.folder_id", searchVo.getId());
        }

        queryWrapper.eq("fi.fclass", '1');
        queryWrapper.eq("fi.create_user", securityUtil.getCurrUser().getId()); // 当前用户
        queryWrapper.eq("fi.deleted", 0);

        queryWrapper.orderByDesc("fi.create_time ");

        IPage<FileVo> athleteBOIPage = null;
        try {
            athleteBOIPage = fileMapper.findPage(page, queryWrapper);
        } catch (Exception e) {
//            throw e;
        }
        return athleteBOIPage;
    }


    /**
     * 根据主表id,获取主表所有附件
     *
     * @param Id 主表id
     * @return List<File>
     */
    @Override
    public List<File> findFiles(String type, String Id) {
        //条件构造器对象
        QueryWrapper<File> queryWrapper = new QueryWrapper<File>();

        if (StrUtil.isNotBlank(Id)) {
            queryWrapper.eq("e.parent_table_id", Id);
        }
        if (StrUtil.isNotBlank(type)) {
            queryWrapper.eq("e.enclosure_type", type);
        }
        queryWrapper.eq("f.deleted", 0);
        queryWrapper.orderByAsc("f.create_time");

        List<File> Files = fileMapper.findFiles(queryWrapper);


        return Files;
    }

    @Override
    public List<File> findFiles(String Id) {
        //条件构造器对象
        QueryWrapper<File> queryWrapper = new QueryWrapper<File>();

        if (StrUtil.isNotBlank(Id)) {
            queryWrapper.eq("e.parent_table_id", Id);
        }
        queryWrapper.eq("f.deleted", 0);
        queryWrapper.orderByDesc("f.create_time");

        List<File> Files = fileMapper.findFiles(queryWrapper);

        return Files;
    }

    /**
     * 文件留存，根据文件名称和文件夹id查询文件
     *
     * @param fileName
     * @param folderId
     * @return
     */
    @Override
    public List<File> folderFiles(String fileName, String folderId) {
        return fileMapper.folderFiles(fileName, folderId);
    }

    /**
     * 获取用户目前所使用的空间的大侠
     *
     * @return
     */
    @Override
    public Long fileUsed() {
        return fileMapper.fileUsed(securityUtil.getCurrUser().getId());
    }

    @Override
    public IPage<File> findByCondition(File file, SearchVo searchVo, Pageable pageable) {

        //        Path<String> nameField = root.get("name");
        //        Path<String> fKeyField = root.get("fKey");
        //        Path<String> typeField = root.get("type");
        //        Path<Integer> locationField = root.get("location");
        //        Path<Date> createTimeField = root.get("createTime");
        //
        //        List<Predicate> list = new ArrayList<Predicate>();
        //
        //        //模糊搜素
        //        if (StrUtil.isNotBlank(file.getName())) {
        //            list.add(cb.like(nameField, '%' + file.getName() + '%'));
        //        }
        //        if (StrUtil.isNotBlank(file.getFKey())) {
        //            list.add(cb.like(fKeyField, '%' + file.getFKey() + '%'));
        //        }
        //        if (StrUtil.isNotBlank(file.getType())) {
        //            list.add(cb.like(typeField, '%' + file.getType() + '%'));
        //        }
        //
        //        if (file.getLocation() != null) {
        //            list.add(cb.equal(locationField, file.getLocation()));
        //        }
        //
        //        //创建时间
        //        if ()) {
        //            Date start = DateUtil.parse(searchVo.getStartDate());
        //            Date end = DateUtil.parse(searchVo.getEndDate());
        //            list.add(cb.between(createTimeField, start, DateUtil.endOfDay(end)));
        //        }
        //分页器对象
        IPage<File> page = new com.baomidou.mybatisplus.extension.plugins.pagination.Page<>();
        page.setSize(pageable.getPageSize());
        page.setCurrent((long) pageable.getPageNumber());

        QueryWrapper<File> queryWrapper = new QueryWrapper();
        queryWrapper.like(StrUtil.isNotBlank(file.getName()), "name", file.getName());
        queryWrapper.like(StrUtil.isNotBlank(file.getFKey()), "f_key", file.getFKey());
        queryWrapper.like(StrUtil.isNotBlank(file.getType()), "type", file.getType());
        queryWrapper.eq(file.getLocation() != null, "location", file.getLocation());

        if (StrUtil.isNotBlank(searchVo.getStartDate())) {
            Date start = DateUtil.parse(searchVo.getStartDate());
            queryWrapper.ge("create_Time", start);
        }
        if (StrUtil.isNotBlank(searchVo.getEndDate())) {
            Date end = DateUtil.parse(searchVo.getEndDate());
            queryWrapper.le("create_Time", end);
        }
        IPage<File> athleteBOIPage = null;
        try {
            athleteBOIPage = fileMapper.selectPage(page, queryWrapper);
        } catch (Exception e) {
            throw e;
        }
        return athleteBOIPage;
    }

    /**
     * 文件留存更新（仅文件留存使用，其他方法不允许调用此方法，否则会造成文件留存混乱）
     * @param files
     */

    @Override
    public void updateAll(List<File> files) {
        for (File file : files) {
            file.setFclass("1");
            saveOrUpdate(file);
        }
    }

    @Override
    public List<File> getListById(String videoUrl) {

        return fileMapper.getListById(videoUrl);
    }
}
