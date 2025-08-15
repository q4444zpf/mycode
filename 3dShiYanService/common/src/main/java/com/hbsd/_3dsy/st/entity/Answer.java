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
@TableName("st_answer")
@ApiModel(value="Answer对象", description="")
public class Answer extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "学生id")
    private String stuId;

    @ApiModelProperty(value = "学期id")
    private String termId;

    @ApiModelProperty(value = "学年")
    private Integer stuYear;

    @ApiModelProperty(value = "年级id")
    private String classId;

    @ApiModelProperty(value = "答案内容")
    private String answerName;

    @ApiModelProperty(value = "答案选项")
    private String answerOption;

    @ApiModelProperty(value = "题目ID")
    private String questionId;

    @ApiModelProperty(value = "知识点id")
    private String kpId;

    @TableField(exist = false)
    @ApiModelProperty(value = "知识点列表")
    private List<AnswerChild> childList;

    @TableField(exist = false)
    @ApiModelProperty(value = "学生名")
    private String realname;

    @TableField(exist = false)
    @ApiModelProperty(value = "学号")
    private String sno;

    @TableField(exist = false)
    @ApiModelProperty(value = "学期名")
    private String termname;

    @TableField(exist = false)
    @ApiModelProperty(value = "年级名")
    private String className;

    @TableField(exist = false)
    @ApiModelProperty(value = "知识点")
    private String koName;

    @TableField(exist = false)
    @ApiModelProperty(value = "教材名")
    private String tmName;

    @TableField(exist = false)
    @ApiModelProperty(value = "小节")
    private String chapterName;

    @TableField(exist = false)
    @ApiModelProperty(value = "章")
    private String chapterPName;

    @TableField(exist = false)
    @ApiModelProperty(value = "错误数")
    private Integer cwcount;

    @TableField(exist = false)
    @ApiModelProperty(value = "正确数")
    private Integer zqcount;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业id")
    private String orgId;

    @TableField(exist = false)
    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @TableField(exist = false)
    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业名")
    private String orgName;

    @TableField(exist = false)
    @ApiModelProperty(value = "院名")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系名")
    private String orgXiName;

    @TableField(exist = false)
    @ApiModelProperty(value = "节id")
    private String cid;

    @TableField(exist = false)
    @ApiModelProperty(value = "章 id")
    private String chapterPid;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程")
    private String currName;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程Id")
    private String currId;





}
