package com.hbsd._3dsy.st.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.hbsd._3dsy.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 操作日志
 * </p>
 *
 * @author zpf
 * @since 2022-04-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_operationlog")
@ApiModel(value="Operationlog对象", description="操作日志")
public class Operationlog extends BaseEntity {

    private static final long serialVersionUID = 1L;



    @ApiModelProperty(value = "操作人")
    @TableField("CREATER")
    private String creater;

    @ApiModelProperty(value = "日志内容")
    @TableField("CONTENT")
    private String content;

    @ApiModelProperty(value = "日志类型 1：登录 2：操作")
    @TableField("LOGTYPE")
    private Integer logtype;



    @ApiModelProperty(value = "操作IP")
    @TableField("loginIp")
    private String loginIp;

    @ApiModelProperty(value = "用户名")
    @TableField("userName")
    private String userName;

    @ApiModelProperty(value = "真实名")
    @TableField("realName")
    private String realName;

    @TableField("createName")
    private String createName;

    @TableField("MecDisNm")
    private String MecDisNm;

    @ApiModelProperty(value = "1：平台 2：投标 3：招标 4建委  5代理")
    private String type;

    @ApiModelProperty(value = "商户编号")
    private String cmpname;

    @ApiModelProperty(value = "信息状态")
    private Integer state;


}
