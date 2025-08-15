package com.hbsd._3dsy.st.entity;

import lombok.Data;

@Data
public class AccessToken {
    private String code;
    private String access_token;
    private long create_time;
    private String create_time_display;
    private long expires_time;
    private String expires_time_display;
    private String un;
    private String dis;

}