package com.hbsd._3dsy.base.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Api_Path {

    @Value("${api_path.config.value}")
    private String API_PATH;

    public String getAPI_PATH() {
        return API_PATH;
    }
}
