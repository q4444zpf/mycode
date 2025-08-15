package com.hbsd._3dsy.st.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;

import java.util.Date;
import java.util.List;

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
 * @since 2021-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_examininfo")
@ApiModel(value = "Examininfo对象", description = "")
public class Examininfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "学生id")
    private String stuId;

    @ApiModelProperty(value = "组考id")
    private String geId;

    @ApiModelProperty(value = "学生答题记录")
    private String answerInfo;

    @ApiModelProperty(value = "开始时间")
    @TableField("startTime")
    private Date startTime;

    @ApiModelProperty(value = "错题ID集合")
    @TableField(value = "errorStr", exist = false)
    private String errorIdStr;

    @ApiModelProperty(value = "错题选项集合")
    @TableField(value = "errorStr", exist = false)
    private String errorAnswerStr;

    @ApiModelProperty(value = "结束时间")
    @TableField("endTime")
    private Date endTime;

    @ApiModelProperty(value = "剩余时间")
    private Integer surTime;

    @ApiModelProperty(value = "成绩")
    private Float achievement;

    @ApiModelProperty(value = "状态 1：待批卷 2：已完成")
    private Integer testState;

    @ApiModelProperty(value = "1：试卷 2:实验")
    private Integer testType;

    @ApiModelProperty(value = "学年")
    private Integer stuYear;

    @ApiModelProperty(value = "学期")
    private String termId;

    @ApiModelProperty(value = "年级")
    private String classId;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业")
    private String currId;

    @ApiModelProperty(value = "附件")
    private String fileUrl;

    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @ApiModelProperty(value = "专业id")
    private String orgId;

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
    @ApiModelProperty(value = "年级")
    private String className;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程名")
    private String currName;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业名")
    private String orgName;

    @TableField(exist = false)
    @ApiModelProperty(value = "院")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系")
    private String orgXiName;

    @TableField(exist = false)
    @ApiModelProperty(value = "实验步骤")
    private List<TestProc> testProcs;

    @TableField(exist = false)
    @ApiModelProperty(value = "习题步骤")
    private List<AnswerChild> answerChildren;

    @TableField(exist = false)
    @ApiModelProperty(value = "试卷名")
    private String tpName;

    @TableField(exist = false)
    @ApiModelProperty(value = "最低分")
    private String minAchievement;

    @TableField(exist = false)
    @ApiModelProperty(value = "最大分")
    private String maxAchievement;

    @TableField(exist = false)
    @ApiModelProperty(value = "试卷名")
    private String avgAchievement;

    @TableField(exist = false)
    @ApiModelProperty(value = "成绩差人数")
    private float mincount;
    @TableField(exist = false)
    @ApiModelProperty(value = "成绩良人数")
    private float midcount;

    @TableField(exist = false)
    @ApiModelProperty(value = "成绩优人数")
    private float maxcount;


}
