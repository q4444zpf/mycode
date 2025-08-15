package com.hbsd._3dsy.sys.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hbsd._3dsy.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author Exrickx
 */
@Data
@TableName("sys_role")
@ApiModel(value = "角色")
public class Role extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "角色名称")
    private String name;

    @ApiModelProperty(value = "角色描述")
    private String description;

    @ApiModelProperty(value = "角色类型")
    private String dataType;

    @ApiModelProperty(value = "更新人")
    private String updateBy2;

    @ApiModelProperty(value = "更新日期")
    private Date updateTime2;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    private Boolean defaultRole;


    @TableField(exist = false)
    @ApiModelProperty(value = "拥有权限")
    private List<RolePermission> permissions;

    @TableField(exist = false)
    @ApiModelProperty(value = "拥有数据权限")
    private List<RoleDepartment> departments;
}
