package com.hbsd._3dsy.st.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class paramVo {
    @ApiModelProperty(value = "用户id")
    private String userId;
    @ApiModelProperty(value = "实验id")
    private String examId;
    @ApiModelProperty(value = "用户类别 1：学生 2：老师")
    private String userType;
    @ApiModelProperty(value = "ticket")
    private String ticket;
}
