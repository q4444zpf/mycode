package com.hbsd._3dsy.sys.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class LogVo {
    @ApiModelProperty("username")
    private String username;
    @ApiModelProperty("type")
    private Integer type;
    @ApiModelProperty("costTime")
    private Date costTime;

    @ApiModelProperty("ipInfo")
    private String ipInfo;

    @ApiModelProperty("logType")
    private Integer logType;

    @ApiModelProperty("requestParam")
    private String requestParam;

    @ApiModelProperty("requestType")
    private String requestType;

    @ApiModelProperty("requestUrl")
    private String requestUrl;
}
