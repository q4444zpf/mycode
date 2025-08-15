package com.hbsd._3dsy.st.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hbsd._3dsy.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author zpf
 * @since 2023-12-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_experexerc_child_step")
@ApiModel(value = "ExperexercChildStep对象", description = "")
public class ExperexercChildStep extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "实验练习id")
    private String exId;

//    @ApiModelProperty(value = "实验模块")
//    private String module;

    @ApiModelProperty(value = "实验步骤")
    private String step;

    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "开始时间")
    private Date startTime;

    @ApiModelProperty(value = "结束时间")
    private Date endTime;

    @ApiModelProperty(value = "最大分数")
    private Double score;

    @ApiModelProperty(value = "最大分数")
    private Double maxScore;

    @ApiModelProperty(value = "计数")
    private Integer repeatCount;

    @ApiModelProperty(value = "说明")
    private String scoringModel;

    @ApiModelProperty(value = "步骤评价")
    private String evaluation;

    @ApiModelProperty(value = "操作是否正确")
    @TableField("isRight")
    private Boolean isRight;

    @ApiModelProperty(value = "信息状态")
    private Integer state;
    @ApiModelProperty(value = "实验用时")
    private Integer timeUsed;

    @ApiModelProperty("实验用时")
    private Integer expectTime;

}
