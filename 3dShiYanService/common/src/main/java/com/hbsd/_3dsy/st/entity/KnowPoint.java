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
@TableName("st_know_point")
@ApiModel(value="KnowPoint对象", description="")
public class KnowPoint extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "知识点名称")
    private String koName;

    @ApiModelProperty(value = "知识点说明")
    private String koRemark;

    @ApiModelProperty(value = "节id")
    private String cId;

    @ApiModelProperty(value = "教材id")
    private String tmId;

    @TableField(exist = false)
    @ApiModelProperty(value = "章名")
    private String chapterPName;

    @TableField(exist = false)
    @ApiModelProperty(value = "章id")
    private String chapterPid;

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
    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @TableField(exist = false)
    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @TableField(exist = false)
    @ApiModelProperty(value = "教材名")
    private String tmName;

    @TableField(exist = false)
    @ApiModelProperty(value = "学期名")
    private String termname;

    @TableField(exist = false)
    @ApiModelProperty(value = "章节名")
    private String chaptername;

    @TableField(exist = false)
    @ApiModelProperty(value = "年级名")
    private String className;



    @TableField(exist = false)
    @ApiModelProperty(value = "课程名")
    private String currName;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业名")
    private String orgName;

    @TableField(exist = false)
    @ApiModelProperty(value = "院名")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系名")
    private String orgXiName;

//    @TableField(exist = false)
//    @ApiModelProperty(value = "考试学生")
//    private String stuId;
//
//    @TableField(exist = false)
//    @ApiModelProperty(value = "考试id")
//    private String anId;








}
