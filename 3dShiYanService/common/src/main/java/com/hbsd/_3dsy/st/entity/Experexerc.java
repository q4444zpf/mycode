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

import java.util.Date;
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
@TableName("st_experexerc")
@ApiModel(value = "Experexerc对象", description = "")
public class Experexerc extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "试卷编号")
    private String stuId;

    @ApiModelProperty(value = "组考id")
    private String expId;

    @ApiModelProperty(value = "成绩")
    private Double score;

    @ApiModelProperty(value = "报告")
    private String report;

    @ApiModelProperty(value = "学期")
    private String termId;

    @ApiModelProperty(value = "年级id")
    private String classId;

    @ApiModelProperty(value = "学年")
    private Integer stuYear;

    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @ApiModelProperty(value = "专业id")
    private String orgId;


    @ApiModelProperty(value = "实际开始时间")
    private Date startTime;


    @ApiModelProperty(value = "实验结束时间")
    private Date endTime;


    @ApiModelProperty(value = "实验用时")
    private Integer timeUsed;


    @ApiModelProperty(value = "实验名称")
    private String title;

    @ApiModelProperty(value = "是否考试")
    private int isTest;


    @ApiModelProperty(value = "接入平台编号：由“实验空间”分配给实验教学项目的编号")
    private String appid;


    @ApiModelProperty(value = "实验平台id")
    private String originId;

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
    @ApiModelProperty(value = "实验名")
    private String experName;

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
    private List<ExperexercChild> experexercChildren;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程id")
    private String currId;

    @TableField(exist = false)
    @ApiModelProperty(value = "练习数")
    private Integer lxcount;

    @TableField(exist = false)
    @ApiModelProperty(value = "成绩")
    private float sumScore;

    @TableField(exist = false)
    @ApiModelProperty(value = "实验类别")
    private String ecName;

    @TableField(exist = false)
    @ApiModelProperty(value = "学生性别")
    private int sex;


    @ApiModelProperty(value = "选择题答案")
    private String answers;

    @ApiModelProperty(value = "选择题分数")
    private float ansScore;

    @ApiModelProperty(value = "选择题正确答案")
    private String rightAnswers;

    @ApiModelProperty(value = "体测成绩得分")
    private String ticeScore;

    @ApiModelProperty(value = "体测成绩明细")
    private String ticeDetail;

    @ApiModelProperty(value = "操作流程成绩得分")
    private String optScore;

    @TableField(exist = false)
    @ApiModelProperty(value = "实验习题")
    private List<ExperexercChildAnsw> experexercChildAnsws;

    @TableField(exist = false)
    @ApiModelProperty(value = "最高成绩")
    private String maxScore;

    @TableField(exist = false)
    @ApiModelProperty(value = "平均成绩")
    private String avgScore;

    @TableField(exist = false)
    @ApiModelProperty(value = "最底成绩")
    private String minScore;

  @TableField(exist = false)
    @ApiModelProperty(value = "实验步骤")
    private List<ExperexercChildStep> experexercChildSteps;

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
