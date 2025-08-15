package com.hbsd._3dsy.sys.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.hbsd._3dsy.common.constant.CommonConstant;
import com.hbsd._3dsy.sys.entity.Permission;
import com.hbsd._3dsy.sys.entity.Role;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

@Data
public class UserVo {

    @ApiModelProperty(value = "ID")
    private String id;

    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "是否删除")
    private Integer deleted;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "姓名")
    private String name;

    @ApiModelProperty(value = "用户名")
    private String username;

    @ApiModelProperty(value = "密码")
    private String password;

    @ApiModelProperty(value = "联系电话")
    private String phone;

    @ApiModelProperty(value = "身份证号")
    private String certificates;

    @ApiModelProperty(value = "部门Id")
    private String departmentId;


    @TableField(exist = false)
    @ApiModelProperty(value = "部门代码")
    private String departmentCode;


    @TableField(exist = false)
    @ApiModelProperty(value = "部门类型(1.总队、2.支队、3.大队、4、中队)")
    private String departmentType;


    @TableField(exist = false)
    @ApiModelProperty(value = "1、支队级 2、大队级3、中队级")
    private String departmentLevel;

    @ApiModelProperty(value = "职务Id")
    private String dutyId;


    @TableField(exist = false)
    @ApiModelProperty(value = "职务")
    private String dutyName;

    @ApiModelProperty(value = "用户类型1、警官 2、士兵")
    private Integer userType;

    private Integer enabled;

    @ApiModelProperty(value = "token")
    private String token;


    @TableField(exist = false)
    @ApiModelProperty(value = "所属部门名称")
    private String departmentTitle;


    @TableField(exist = false)
    @ApiModelProperty(value = "用户拥有角色")
    private List<Role> roles;


    @TableField(exist = false)
    @ApiModelProperty(value = "用户拥有的权限")
    private List<Permission> permissions;


    @TableField(exist = false)
    @ApiModelProperty(value = "导入数据时使用")
    private Integer defaultRole;

    @ApiModelProperty(value = "状态 默认0正常 -1拉黑")
    private Integer status = CommonConstant.USER_STATUS_NORMAL;
}
