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
 * @author jddkz
 * @since 2024-04-02
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_error_subject")
@ApiModel(value = "ErrorSubject对象", description = "")
public class ErrorSubject extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "题目ID")
    private String questionId;

    @ApiModelProperty(value = "题目选项")
    private String optionAnswer;

    @ApiModelProperty(value = "正确答案")
    private String rightAnswer;

    @ApiModelProperty(value = "选项")
    private String optionItem;

    @TableField(exist = false)
    @ApiModelProperty(value = "题目选项")
    private Object optionAnswerShow;

    @TableField(exist = false)
    @ApiModelProperty(value = "问题ID")
    private String subId;

    @TableField(exist = false)
    @ApiModelProperty(value = "题目内容")
    private String subjectContent;

    @TableField(exist = false)
    @ApiModelProperty(value = "问题类型 (1:单选 2：多选 3：填空 4：解答)")
    private Integer subType;

    @TableField(exist = false)
    @ApiModelProperty(value = "试卷ID")
    private String testId;

    @TableField(exist = false)
    @ApiModelProperty(value = "试卷名称")
    private String testName;

    @TableField(exist = false)
    @ApiModelProperty(value = "选项列表")
    private List<Option> options;

    @TableField(exist = false)
    @ApiModelProperty(value = "真实名称")
    private String realname;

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
