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
@TableName("st_subject")
@ApiModel(value="Subject对象", description="")
public class Subject extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "题目编号")
    private Integer subjectName;


    @ApiModelProperty(value = "知识点id")
    private String kpId;

    @ApiModelProperty(value = "题目内容")
    private String subjectContent;

    @ApiModelProperty(value = "答案")
    private String answer;

    @ApiModelProperty(value = "解析")
    private String analysis;

    @ApiModelProperty(value = "类型1:单选 2：多选 3：填空 4：解答")
    private Integer subType;

    @ApiModelProperty(value = "章节id")
    private String cId;

    @ApiModelProperty(value = "教材id")
    private String tmId;





    @TableField(exist = false)
    @ApiModelProperty(value = "选项列表")
    private List<Option> option;

    @TableField(exist = false)
    @ApiModelProperty(value = "节")
    private String chaptername;

    @TableField(exist = false)
    @ApiModelProperty(value = "章名")
    private String chapterPName;



    @TableField(exist = false)
    @ApiModelProperty(value = "教材")
    private String tmname;

    @TableField(exist = false)
    @ApiModelProperty(value = "知识点")
    private String koName;


    @TableField(exist = false)
    @ApiModelProperty(value = "年级id")
    private String classId;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程id")
    private String currId;

    @TableField(exist = false)
    @ApiModelProperty(value = "学期id")
    private String termId;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业id")
    private String orgId;

    @TableField(exist = false)
    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @TableField(exist = false)
    @ApiModelProperty(value = "院id")
    private String orgYuanId;



    @TableField(exist = false)
    @ApiModelProperty(value = "章id")
    private String chapterPid;



    @TableField(exist = false)
    @ApiModelProperty(value = "年级名")
    private String className;



    @TableField(exist = false)
    @ApiModelProperty(value = "课程名")
    private String currName;



    @TableField(exist = false)
    @ApiModelProperty(value = "学期名")
    private String termname;


    @TableField(exist = false)
    @ApiModelProperty(value = "专业名")
    private String orgName;


    @TableField(exist = false)
    @ApiModelProperty(value = "系名")
    private String orgXiName;


    @TableField(exist = false)
    @ApiModelProperty(value = "院名")
    private String orgYuanName;



}
