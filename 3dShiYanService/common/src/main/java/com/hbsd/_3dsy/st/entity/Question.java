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
 * @since 2021-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_question")
@ApiModel(value="Question对象", description="")
public class Question extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "试卷编号")
    private String testId;

    @ApiModelProperty(value = "题目编号")
    private String subId;

    @ApiModelProperty(value = "分数")
    private Float fraction;

    @ApiModelProperty(value = "序号")
    private Integer qindex;

    @TableField(exist = false)
   @ApiModelProperty(value = "答案")
    private String answer;

    @TableField(exist = false)
    @ApiModelProperty(value = "解析")
    private String analysis;

    @TableField(exist = false)
    @ApiModelProperty(value = "类型1:单选 2：多选 3：填空 4：解答")
    private String subType;

    @TableField(exist = false)
    @ApiModelProperty(value = "题目内容")
    private String subName;

    @TableField(exist = false)
    @ApiModelProperty(value = "试卷名")
    private Integer tpname;

    @TableField(exist = false)
    @ApiModelProperty(value = "题目")
    private Subject subject;

    @TableField(exist = false)
    @ApiModelProperty(value = "选项列表")
    private List<Option> option;


}
