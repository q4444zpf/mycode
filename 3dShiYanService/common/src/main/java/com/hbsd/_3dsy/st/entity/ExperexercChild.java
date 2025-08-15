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
 * 
 * </p>
 *
 * @author zpf
 * @since 2022-04-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_experexerc_child")
@ApiModel(value="ExperexercChild对象", description="")
public class ExperexercChild extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "实验练习id")
    private String exId;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "成绩")
    private String num;

    @ApiModelProperty(value = "得分")
    private String score;

    @ApiModelProperty(value = "得分")
    private Float intscore;

    @ApiModelProperty(value = "加分")
    @TableField("addScore")
    private Float addScore;

    @ApiModelProperty(value = "流程得分")
    @TableField("Process")
    private Float Process;


}
