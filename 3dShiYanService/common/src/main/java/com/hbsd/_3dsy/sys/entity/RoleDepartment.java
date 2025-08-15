package com.hbsd._3dsy.sys.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hbsd._3dsy.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author Exrick
 */
@Data
@TableName("sys_role_department")
@ApiModel(value = "角色部门")
public class RoleDepartment extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "department_id")
    private String departmentId;

    @ApiModelProperty(value = "role_id")
    private String roleId;

    @ApiModelProperty(value = "update_by")
    private String updateBy;

    @ApiModelProperty(value = "update_time")
    private Date updateTime;
}