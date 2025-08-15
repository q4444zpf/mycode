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
 * @since 2021-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_theory_study")
@ApiModel(value="TheoryStudy对象", description="")
public class TheoryStudy extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "学生id")
    private String stuId;

    @ApiModelProperty(value = "理论id")
    private String theoryId;

    @ApiModelProperty(value = "学期")
    private Integer termId;

    @ApiModelProperty(value = "年级id")
    private String classId;

    @ApiModelProperty(value = "附件")
    private String fileUrl;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程id")
    private String currId;

    @TableField(exist = false)
    @ApiModelProperty(value = "理论")
    private String thName;

    @TableField(exist = false)
    @ApiModelProperty(value = "学生名")
    private String realname;

    @TableField(exist = false)
    @ApiModelProperty(value = "学号")
    private String sno;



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
    @ApiModelProperty(value = "知识点")
    private String kpName;

    @TableField(exist = false)
    @ApiModelProperty(value = "教材名")
    private String tmName;

    @TableField(exist = false)
    @ApiModelProperty(value = "学期名")
    private String termname;

    @TableField(exist = false)
    @ApiModelProperty(value = "节名")
    private String chaptername;


    @TableField(exist = false)
    @ApiModelProperty(value = "章名")
    private String chapterPname;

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


}
