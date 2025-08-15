package com.hbsd._3dsy.st.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.hbsd._3dsy.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * <p>
 * 
 * </p>
 *
 * @author zpf
 * @since 2021-07-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_answer_child")
@ApiModel(value="AnswerChild对象", description="")
public class AnswerChild extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "题目id")
    private String subjectId;

    @ApiModelProperty(value = "答案")
    private String answer;

    @ApiModelProperty(value = "是否正确")
    private Integer isYes;

    @ApiModelProperty(value = "练习id")
    private String anId;

    @ApiModelProperty(value = "题目名称")
    private String subjectName;

    @ApiModelProperty(value = "类型 1：练习  2，考试")
    private Integer anType;

    @ApiModelProperty(value = "项目编号 ")
    private Integer subjectNo;

    @ApiModelProperty(value = "正确答案")
    private String answerYes;

    @ApiModelProperty(value = "解析")
    private String analysis;

    @ApiModelProperty(value = "类型")
    private Integer subType;

    @TableField(exist = false)
    @ApiModelProperty(value = "选项列表")
    private List<Option> option;





}
