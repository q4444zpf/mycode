package com.hbsd._3dsy.sys.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


import java.util.Date;

@Data
public class FileVo {

    @ApiModelProperty(value = "ID")
    private String id;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;


    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "原文件名")
    private String name;

    @ApiModelProperty(value = "存储文件名")
    private String fKey;

    @ApiModelProperty(value = "大小")
    private Long fileSize;

    @ApiModelProperty(value = "文件类型")
    private String type;

    @ApiModelProperty(value = "路径")
    private String url;

    @ApiModelProperty(value = "文件夹（文件留存）")
    private String folderId;

    @ApiModelProperty(value = "文件种类，认为系统附件，1为文件留存")
    private String fclass;

    @ApiModelProperty(value = "文件路径")
    private String pParth;

    @ApiModelProperty(value = "文件路径")
    private String uname;
}
