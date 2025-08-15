package com.hbsd._3dsy.common.utils;


import com.hbsd._3dsy.common.properties.MinioProperties;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.InputStream;

/**
 * 工具类
 * 爪哇笔记：https://blog.52itstyle.vip
 */
@Component
@Configuration
//@EnableConfigurationProperties({MinioProperties.class})
public class MinIoUtils {

    @Autowired
    private MinioProperties minIo;

    public MinIoUtils() {
    }

    private MinioClient instance;

    @PostConstruct
    public void init() {

        instance = MinioClient.builder()
                .endpoint(minIo.getUrl())
                .credentials(minIo.getAccessKey(), minIo.getSecretKey())
                .build();
    }

    /**
     * 判断 bucket是否存在
     *
     * @param bucketName
     * @return
     */
    public boolean bucketExists(String bucketName) {
        try {
            return instance.bucketExists(bucketName);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * 创建 bucket
     *
     * @param bucketName
     */
    public void makeBucket(String bucketName) {
        try {
            boolean isExist = instance.bucketExists(bucketName);
            if (!isExist) {
                instance.makeBucket(bucketName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 文件上传
     *
     * @param bucketName
     * @param objectName
     * @param filename
     */
    public void putObject(String bucketName, String objectName, String filename) {
        try {
            instance.putObject(bucketName, objectName, filename, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /*

     */
    public void putObject(String bucketName, String objectName, InputStream inputStream, long size, String contentType) {
        try {
            // Check whether 'my-bucketname' exists or not.
            boolean found =
                    instance.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (found) {
                System.out.println("my-bucketname:" + bucketName + " exists");
            } else {
                System.out.println("my-bucketname:" + bucketName + " does not exist");

                instance.makeBucket(
                        MakeBucketArgs.builder()
                                .bucket(bucketName)
                                .build());
            }
            //检查路径是否存在


            instance.putObject(
                    PutObjectArgs.builder().bucket(bucketName).object(objectName).stream(
                            inputStream, size, -1)
                            .contentType(contentType)
                            .build());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 删除文件
     *
     * @param bucketName
     * @param objectName
     */
    public void removeObject(String bucketName, String objectName) {
        try {
            instance.removeObject(bucketName, objectName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    //省略各种CRUD
}
