package com.hbsd._3dsy.common.utils;

import javax.servlet.http.HttpServletResponse;
import java.io.*;

/**
 * @program: nybz
 * @description: 下载文件
 * @author: 张鹏飞
 * @create: 2020-01-03 22:10
 */
public class DownloadFile {

    public static void out(String filePath, HttpServletResponse res){

        File file=new File(filePath);
        res.setHeader("content-type", "application/octet-stream");
        res.setContentType("application/octet-stream");
        res.setHeader("Content-Disposition", "attachment; filename=" + file.getName());
        byte[] buff = new byte[1024];
        BufferedInputStream bis = null;
        OutputStream os = null;

        try {
            os = res.getOutputStream();
            bis = new BufferedInputStream(new FileInputStream(file));
            int i = bis.read(buff);

            while (i != -1) {
                os.write(buff, 0, buff.length);
                os.flush();
                i = bis.read(buff);
            }
        } catch ( IOException e ) {
            e.printStackTrace();
        } finally {
            if (bis != null) {
                try {
                    bis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
//        System.out.println("export file finish");
    }

}
