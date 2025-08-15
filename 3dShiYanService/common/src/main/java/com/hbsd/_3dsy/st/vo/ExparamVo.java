package com.hbsd._3dsy.st.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ExparamVo {
    @ApiModelProperty(value = "用户id")
    private String userId;
    @ApiModelProperty(value = "实验id")
    private String examId;
    @ApiModelProperty(value = "用户类别 1：学生 2：老师")
    private String userType;
    @ApiModelProperty(value = "姓名")
    private String realName;
    @ApiModelProperty(value = "学号")
    private String sno;
   @ApiModelProperty(value = "年级名")
    private String className;
    @ApiModelProperty(value = "开始时间")
    private String startTime;
    @ApiModelProperty(value = "结束时间")
    private String endTime;
    @ApiModelProperty(value = "页号")
    private int pageNumber=1;

    @ApiModelProperty(value = "页面大小")
    private int pageSize=10;

    @ApiModelProperty(value = "排序字段")
    private String sort;

    @ApiModelProperty(value = "排序方式 asc/desc")
    private String order;
}
