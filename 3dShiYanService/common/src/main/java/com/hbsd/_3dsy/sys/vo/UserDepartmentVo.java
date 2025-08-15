package com.hbsd._3dsy.sys.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class UserDepartmentVo implements Serializable {


    @TableField(exist = false)
    @ApiModelProperty(value = "Id")
    private String id;


    @TableField(exist = false)
    @ApiModelProperty(value = "姓名")
    private String name;


    @TableField(exist = false)
    @ApiModelProperty(value = "部门名称")
    private String department;


    @TableField(exist = false)
    @ApiModelProperty(value = "部门代码")
    private String departmentCode;
}