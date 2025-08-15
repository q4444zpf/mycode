package com.hbsd._3dsy.t.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

import com.hbsd._3dsy.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 *
 * </p>
 *
 * @author zpf
 * @since 2021-06-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_return")
@ApiModel(value = "Return对象", description = "")
public class Return extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "订单号")
    private String orderNumber;

    @ApiModelProperty(value = "订单详细表")
    private String orderDetailId;

    @ApiModelProperty(value = "退还数量")
    private Integer returnCount;

    @ApiModelProperty(value = "退还时间")
    private Date returnTime;

    @ApiModelProperty(value = "退还押金")
    private BigDecimal returnDeposit;

    @ApiModelProperty(value = "农户补贴")
    private BigDecimal farmerSubsidy;

    @ApiModelProperty(value = "站点补贴")
    private BigDecimal departmentSubsidy;

    @ApiModelProperty(value = "更新人")
    private String updateBy;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "商品")
    private String goodName;

    @TableField(exist = false)
    @ApiModelProperty(value = "商品包装类型")
    private String packageCategory;


}
