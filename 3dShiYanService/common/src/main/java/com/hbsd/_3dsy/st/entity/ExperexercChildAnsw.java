package com.hbsd._3dsy.st.entity;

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
 * @since 2023-12-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_experexerc_child_answ")
@ApiModel(value="ExperexercChildAnsw对象", description="")
public class ExperexercChildAnsw extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "实验练习id")
    private String exId;

    @ApiModelProperty(value = "选择题目")
    private String title;

    @ApiModelProperty(value = "选项")
    private String options;

    @ApiModelProperty(value = "用户答案，保存的是选项的索引")
    @TableField("userAnswer")
    private String userAnswer;

    @ApiModelProperty(value = "用户选择是否正确")
    @TableField("isRight")
    private Boolean isRight;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "分数")
    private float score;

    @ApiModelProperty(value = "正确答案")
    private String questAns;

    @TableField(exist = false)
    @ApiModelProperty(value = "真实名称")
    private String realname;


    @TableField(exist = false)
    @ApiModelProperty(value = "实验名称")
    private String exName;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业名")
    private String orgName;

    @TableField(exist = false)
    @ApiModelProperty(value = "院")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系")
    private String orgXiName;



}
