package com.hbsd._3dsy.t.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hbsd._3dsy.common.vo.SearchVo;
import com.hbsd._3dsy.t.entity.File;
import com.hbsd._3dsy.t.vo.FileVo;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
public interface IFileService extends IService<File> {
    IPage<FileVo> findPage(SearchVo searchVo, Pageable pageable);

    /**
     * /**根据主表id,获取主表所有附件
     *
     * @param type 文件类型（图片、附件、其他等）
     * @param Id
     * @return
     */
    List<File> findFiles(String type, String Id);

    /**
     * 根据主表id,获取主表所有附件
     *
     * @param Id
     * @return List<File>
     */
    List<File> findFiles(String Id);

    /**
     * 文件留存，根据文件名称和文件夹id查询文件
     * @param fileName
     * @param folderId
     * @return
     */
    List<File> folderFiles(String fileName, String folderId);

    /**
     * 获取用户目前所使用的空间的大侠
     * @return
     */
    Long fileUsed();
    /**
     * 多条件获取列表
     *
     * @param file
     * @param searchVo
     * @param pageable
     * @return
     */
    IPage<File> findByCondition(File file, SearchVo searchVo, Pageable pageable);

    void updateAll(List<File> files);

    List<File> getListById(String videoUrl);
}
