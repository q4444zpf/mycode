package com.hbsd._3dsy.sys.manager;

import com.hbsd._3dsy.sys.manager.impl.LocalFileManage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 工厂模式
 * @author Exrick
 */
@Component
public class FileManageFactory {

    @Autowired
    private LocalFileManage localFileManage;

    /**
     * 使用配置的服务上传时location传入null 管理文件时需传入存储位置location
     * @param location
     * @return
     */
    public FileManage getFileManage(Integer location) {
        return localFileManage;
    }
}
