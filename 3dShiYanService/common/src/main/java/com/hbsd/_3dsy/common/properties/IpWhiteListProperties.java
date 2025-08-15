package com.hbsd._3dsy.common.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

/**
 * @program: nybz
 * @description: IgnoredUrlsProperties
 * @author: 张鹏飞
 * @create: 2019-09-19 16:28
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "ip-white-list")
public class IpWhiteListProperties {
    private List<String> ips = new ArrayList<>();
}
