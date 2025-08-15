package com.hbsd._3dsy.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Created by Administrator on 2019/7/27 0027.
 */
@Data
@Component
@ConfigurationProperties(prefix="online")
public class OnLineConfig {
    private String loadPath;
    private String qrCodeUrl;
    private String zipUpFileName;
    private String zipUpFileUrl;
    private String vodieurl;
    private String fvodieurl;
    private String shiYanPath;
//    public String getLoadPath() {
//        return loadPath;
//    }
//
//    public void setLoadPath(String loadPath) {
//        this.loadPath = loadPath;
//    }
}
