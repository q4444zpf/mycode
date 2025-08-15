package com.hbsd._3dsy.common.utils;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/**
 * Created by Administrator on 2018/4/28.
 */
@Component
public class UploadImage {

    public static String upload(MultipartFile upload, String imagesSavePath) throws IOException {
        String newFileName = "";
        File f = new File(imagesSavePath);
        //路径是否存在，不存在创建
        if (!f.exists() && !f.isDirectory()) {
            f.mkdirs();
        }
        if (upload != null && !upload.isEmpty()) {
            String fileName = upload.getOriginalFilename();
            String extensionName = fileName.substring(fileName.lastIndexOf(".") + 1);
            newFileName = UUID.randomUUID().toString().replace("-", "") + "." + extensionName;
            InputStream is = upload.getInputStream();
            FileOutputStream fos = new FileOutputStream(imagesSavePath + newFileName);
            byte[] buffer = new byte[8192];
            int count = 0;
            while ((count = is.read(buffer)) > 0) {
                fos.write(buffer, 0, count);
            }
            fos.close();
            is.close();
        } else {
            newFileName = "";
        }

        return newFileName;
    }
}
