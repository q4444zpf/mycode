package com.hbsd._3dsy.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Created by Administrator on 2018/5/2.
 */
@Component
@ConfigurationProperties(prefix="myfile")
@Data
public class MyFileConfig {
    private  String tempPath;
}
