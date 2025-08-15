package com.hbsd._3dsy.common.utils;

import cn.hutool.core.date.DateUtil;
import com.hbsd._3dsy.common.config.MyFileConfig;
import com.hbsd._3dsy.common.exception.XbootException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.*;

/**
 * @author Exrick
 */
@Slf4j
@Component
public class LocalFileManages {

    @Resource
    MyFileConfig myFileConfig;
    /**
     * 实则为路径上传
     * @param inputStream
     * @param key
     * @param file
     * @return
     */
    public String inputStreamUpload(InputStream inputStream, String key, MultipartFile file) {

        String os = myFileConfig.getTempPath();
        String day = DateUtil.format(DateUtil.date(), "yyyyMMdd");
        String path =os+(os.substring(os.length()-1).equals("\\")?"": "\\") + day;
        File dir = new File(path);
        if(!dir.exists()){
            dir.mkdirs();
        }
        File f = new File(path+(path.endsWith("\\")?"":"\\") + key);
        if(f.exists()){
            throw new XbootException("文件名已存在");
        }
        try {
            file.transferTo(f);
            return path + "\\" + key;
        } catch (IOException e) {
            log.error(e.toString());
            throw new XbootException("上传文件出错");
        }
    }

    /**
     * 注意此处需传入url
     * @param url
     * @param toKey
     * @return
     */
    public String renameFile(String url, String toKey) {

        String result = copyFile(url, toKey);
        deleteFile(url);
        return result;
    }

    /**
     * 注意此处需传入url
     * @param url
     * @param toKey
     * @return
     */
    public String copyFile(String url, String toKey) {

        File file = new File(url);
        FileInputStream i = null;
        FileOutputStream o = null;

        try {
            i = new FileInputStream(file);

            o = new FileOutputStream(new File(file.getParentFile() + "\\" + toKey));

            byte[] buf = new byte[1024];
            int bytesRead;

            while ((bytesRead = i.read(buf))>0){
                o.write(buf, 0, bytesRead);
            }

            i.close();
            o.close();
            return file.getParentFile() + "\\" + toKey;
        } catch (IOException e) {
            log.error(e.toString());
            throw new XbootException("复制文件出错");
        }
    }

    /**
     * 注意此处需传入url
     * @param url
     */
    public void deleteFile(String url) {

        File file = new File(url);
        file.delete();
    }

    /**
     * 读取文件
     * @param url
     * @param response
     */
    public static void view(String url, HttpServletResponse response){

        File file = new File(url);
        FileInputStream in = null;
        OutputStream out = null;

        try {
            if (file.exists()) {
                in = new FileInputStream(file);
                out = response.getOutputStream();

                byte[] buf = new byte[1024];
                int bytesRead;

                while ((bytesRead = in.read(buf)) > 0) {
                    out.write(buf, 0, bytesRead);
                    out.flush();
                }
            }
        } catch (IOException e) {

        } finally {
            if(out!=null){
                try {
                    in.close();
                    out.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
