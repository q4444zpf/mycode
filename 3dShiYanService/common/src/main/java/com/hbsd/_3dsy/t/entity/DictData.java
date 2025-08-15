package com.hbsd._3dsy.t.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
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
 * @since 2021-05-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_dict_data")
@ApiModel(value="DictData对象", description="")
public class DictData extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String code;

    private String description;

    private String dictId;

    private Integer dictLevel;

    private String parentCode;

    private String parentId;

    private String parentViewId;

    private BigDecimal sortOrder;

    private Integer status;

    private String title;

    private String value;


    @TableField(exist = false)
    @ApiModelProperty(value = "父级名称")
    private String parentTitle;
}
