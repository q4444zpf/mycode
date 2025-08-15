package com.hbsd._3dsy.sys.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @program: nybz
 * @description: 部门目录树
 * @author: 张鹏飞
 * @create: 2019-12-11 11:40
 */
@Data
public class DepartmentTreeVo implements Serializable {
    private static final long serialVersionUID = 1L;
    @ApiModelProperty(value = "部门Code")
    String code;
    @ApiModelProperty(value = "部门名称")
    String Title;
    @ApiModelProperty(value = "部门ID")
    String Id;
    @ApiModelProperty(value = "部门编号")
    private String departmentCode;
    @ApiModelProperty(value = "子部门")
    List<DepartmentTreeVo> children;

    @ApiModelProperty(value = "parent_id")
    private String parentId;
    @ApiModelProperty(value = "name")
    private String name;
    @ApiModelProperty(value = "province")
    private String province;
    @ApiModelProperty(value = "city")
    private String city;
    @ApiModelProperty(value = "district")
    private String district;
    @ApiModelProperty(value = "district")
    private String town;



}
