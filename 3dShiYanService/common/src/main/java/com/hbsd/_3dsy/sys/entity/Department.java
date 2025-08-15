package com.hbsd._3dsy.sys.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hbsd._3dsy.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * <p>
 * 部门
 * </p>
 *
 * @author q4444zpf
 * @since 2019-09-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@ApiModel(value = "Department对象", description = "部门")
@TableName("sys_department")
public class Department extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "部门名称")
    private String title;

    @ApiModelProperty(value = "部门类型")
    private String departmentType;

    @ApiModelProperty(value = "部门编号")
    private String departmentCode;

    @ApiModelProperty(value = "部门级别")
    private String departmentLevel;

    @ApiModelProperty(value = "父id")
    private String parentId;

    @ApiModelProperty(value = "是否父节点")
    private Boolean isParent;

    @ApiModelProperty(value = "排序")
    private BigDecimal sortOrder;

    @ApiModelProperty(value = "部门分组")
    private String departmentCategory;

    @ApiModelProperty(value = "编制")
    private Integer organization;

    @ApiModelProperty(value = "是否地图上显示")
    private Integer isMap;

    @ApiModelProperty(value = "地图标点图片")
    private String mapIcon;

    @ApiModelProperty(value = "经度")
    private String longitude;

    @ApiModelProperty(value = "纬度")
    private String latitude;

    @ApiModelProperty(value = "地图展示图片大小")
    private Integer mapSize;

    @ApiModelProperty(value = "部门负责人")
    private String mainHeader;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "所属区域")
    private String departmentArea;

    @ApiModelProperty(value = "详细地址")
    private String departmentAddress;

    @ApiModelProperty(value = "联系电话")
    private String headerPhone;

    @TableField(exist = false)
    @ApiModelProperty(value = "父节点名称")
    private String parentTitle;


    // --自定义节点
    @TableField(exist = false)
    @ApiModelProperty(value = "父节点Code")
    private String parentCode;


}
