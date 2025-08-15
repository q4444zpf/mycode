package com.hbsd._3dsy.sys.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.util.List;

import com.hbsd._3dsy.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 帐号
 * </p>
 *
 * @author q4444zpf
 * @since 2019-09-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@ApiModel(value = "User对象", description = "帐号")
@TableName("sys_user")
public class User extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "姓名")
    private String name;

    @ApiModelProperty(value = "用户名")
    @TableField("user_name")
    private String username;

    @ApiModelProperty(value = "密码")
    private String password;

    private String departmentId;

    @ApiModelProperty(value = "用户类型")
    private String userType;

    @ApiModelProperty(value = "联系电话")
    private String phone;

    @ApiModelProperty(value = "身份证号")
    private String certificates;

    @ApiModelProperty(value = "是否禁用")
    private Integer enabled;
    @TableField(exist = false)
    @ApiModelProperty(value = "部门编号")
    private String departmentCode;

    @ApiModelProperty(value = "用户状态")
    private Integer status;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "token")
    private String token;

    @ApiModelProperty(value = "部门路径")
    private String departmentJson;

    @TableField(exist = false)
    @ApiModelProperty(value = "所属部门名称")
    private String departmentTitle;

    @TableField(exist = false)
    @ApiModelProperty(value = "部门类型(1.物业，2.公安局，3、管理员)")
    private String departmentType;

    @TableField(exist = false)
    @ApiModelProperty(value = "用户拥有角色")
    private List<Role> roles;

    @TableField(exist = false)
    @ApiModelProperty(value = "用户拥有角色")
    private List<String> rolesarry;

    @TableField(exist = false)
    @ApiModelProperty(value = "用户拥有角色名称")
    private String rolesName;

    @TableField(exist = false)
    @ApiModelProperty(value = "用户拥有角色Id")
    private String roleId;

    @TableField(exist = false)
    @ApiModelProperty(value = "用户拥有的权限")
    private List<Permission> permissions;

    @ApiModelProperty(value = "单位")
    private String orgId;

    @ApiModelProperty(value = "院")
    private String orgYuanId;

    @ApiModelProperty(value = "系")
    private String orgXiId;

    @ApiModelProperty(value = "课程")
    private String currId;

    @ApiModelProperty(value = "年级")
    private String classId;

    @ApiModelProperty(value = "学期")
    private String termId;

    @ApiModelProperty(value = "真实名称")
    private String realName;

    @TableField(exist = false)
    @ApiModelProperty(value = "单位名称")
    private String orgName;

    @TableField(exist = false)
    @ApiModelProperty(value = "院")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系")
    private String orgXiName;

    @TableField(exist = false)
    @ApiModelProperty(value = "年级")
    private String className;

    @TableField(exist = false)
    @ApiModelProperty(value = "学期")
    private String termname;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程")
    private String currName;

    @TableField(exist = false)
    @ApiModelProperty(value = "数量")
    private Integer szcount;





}
