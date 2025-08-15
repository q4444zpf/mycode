package com.hbsd._3dsy.sys.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class MessageMenuVo {
    @ApiModelProperty(value = "用户id")
    private String userId;

    @ApiModelProperty(value = "目标表id")
    private String targetId;

    @ApiModelProperty(value = "目标路由")
    private String router;

}
