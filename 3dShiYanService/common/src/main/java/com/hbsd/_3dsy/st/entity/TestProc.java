package com.hbsd._3dsy.st.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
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
 * @since 2021-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_test_proc")
@ApiModel(value="TestProc对象", description="")
public class TestProc extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "试卷编号")
    private String stuId;

    @ApiModelProperty(value = "学生实验id")
    private String exId;

    @ApiModelProperty(value = "步骤名")
    private String tpName;

    @ApiModelProperty(value = "步骤序")
    private Integer tpNo;

    @ApiModelProperty(value = "实验步骤开始时间")
    private Date startTime;

    @ApiModelProperty(value = "实验步骤结束时间")
    private Date endTime;

    @ApiModelProperty(value = "实验步骤用时")
    private Integer timeUsed;

    @ApiModelProperty(value = "实验步骤合理用时")
    private Integer expectTime;


    @ApiModelProperty(value = "实验步骤得分")
    private Integer score;

    @ApiModelProperty(value = "实验步骤满分")
    private Integer maxScore;

    @ApiModelProperty(value = "实验步骤操作次数")
    private Integer repeatCount;

    @ApiModelProperty(value = "实验步骤评价")
    private String evaluation;

    @ApiModelProperty(value = "实验步骤考察点")
    private String scoringModel;


    @ApiModelProperty(value = "1：练习 2：考试")
    private String tpType;

    @ApiModelProperty(value = "组考id")
    private String geId;


}
