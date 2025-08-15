package com.hbsd._3dsy.t.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.hbsd._3dsy.t.entity.File;
import com.hbsd._3dsy.t.vo.FileVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
public interface FileMapper extends BaseMapper<File> {
    IPage<FileVo> findPage(IPage<FileVo> page,
                           @Param("ew") QueryWrapper<FileVo> queryWrapper)
            throws Exception;

    /*
     * 查询主表的所有附件*/
    List<File> findFiles(@Param("ew") QueryWrapper<File> queryWrapper);

    /**
     * 文件留存，根据文件名称和文件夹id查询文件
     *
     * @param fileName
     * @param folderId
     * @return
     */
    List<File> folderFiles(@Param("fileName") String fileName, @Param("folderId") String folderId);

    /**
     * 获取用户目前所使用的空间的大侠
     * @param uid 用户id
     * @return
     */
    Long fileUsed(@Param("uid") String uid);

    List<File> getListById(String videoUrl);
}
