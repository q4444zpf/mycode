package com.hbsd._3dsy.st.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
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
@TableName("st_groupexam")
@ApiModel(value="Groupexam对象", description="")
public class Groupexam extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "考试名称")
    private String testname;

    @ApiModelProperty(value = "课程id")
    private String currId;

    @ApiModelProperty(value = "学年")
    private Integer stuYear;

    @ApiModelProperty(value = "年级")
    private String classId;

    @ApiModelProperty(value = "学期")
    private String termId;

    @ApiModelProperty(value = "考试项 id")
    private String testId;

    @ApiModelProperty(value = "1：试卷 2:实验")
    private Integer testType;

    @ApiModelProperty(value = "满分")
    private Integer fullMark;

    @ApiModelProperty(value = "考试开始时间")
    private Date teststart;

    @ApiModelProperty(value = "考试结束时间")
    private Date testend;

    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @ApiModelProperty(value = "专业id")
    private String orgId;

    @TableField(exist = false)
    @ApiModelProperty(value = "年级id")
    private String className;


    @TableField(exist = false)
    @ApiModelProperty(value = "试卷名")
    private String testPageName;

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
    @ApiModelProperty(value = "院")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系")
    private String orgXiName;

    @TableField(exist = false)
    @ApiModelProperty(value = "链接")
    private String experlink;




}
