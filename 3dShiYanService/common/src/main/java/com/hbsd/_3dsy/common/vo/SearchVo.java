package com.hbsd._3dsy.common.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author Exrickx
 */
@Data
public class SearchVo implements Serializable {

    @ApiModelProperty(value = "表Id")
    private String Id;

    @ApiModelProperty(value = "表父Id")
    private String pId;

    @ApiModelProperty(value = "用户id")
    private String userId;

    @ApiModelProperty(value = "单位code单项")
    private String department;

    @ApiModelProperty(value = "单位code全项")
    private String departmentCode;

    @ApiModelProperty(value = "角色")
    private String role;

    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "登陆账号")
    private String username;

    @ApiModelProperty(value = "电话")
    private String phone;

    @ApiModelProperty(value = "身份证号")
    private String zjhm;

    @ApiModelProperty(value = "类型")
    private String type;

    @ApiModelProperty(value = "分组")
    private String group;

    @ApiModelProperty(value = "类别")
    private String subject;

    @ApiModelProperty(value = "年度")
    private Integer year;

    @ApiModelProperty(value = "月份")
    private Integer month;

    @ApiModelProperty(value = "级别")
    private Integer level;

    @ApiModelProperty(value = "状态")
    private Integer state;
    @ApiModelProperty(value = "状态")
    private Integer status;

    @JsonFormat(shape= JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    @ApiModelProperty(value = "起始日期")
    private String startDate;

    @JsonFormat(shape=JsonFormat.Shape.STRING,pattern="yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    @ApiModelProperty(value = "结束日期")
    private String endDate;


    @ApiModelProperty(value = "开始年度")
    private Integer startYear;

    @ApiModelProperty(value = "开始月份")
    private Integer startMonth;

    @ApiModelProperty(value = "结束年度")
    private Integer endYear;

    @ApiModelProperty(value = "结束月份")
    private Integer endMonth;

}
