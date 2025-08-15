package com.hbsd._3dsy.st.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import java.util.List;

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
@TableName("st_test_page")
@ApiModel(value="TestPage对象", description="")
public class TestPage extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "试卷名")
    private String tpName;

    @ApiModelProperty(value = "出卷教师编号")
    private String userId;

    @ApiModelProperty(value = "答卷时间")
    private Date answerTime;

    @ApiModelProperty(value = "学年")
    private Integer stuYear;

    @ApiModelProperty(value = "学期")
    private String termId;

    @ApiModelProperty(value = "课程id")
    private String currId;

    @ApiModelProperty(value = "年级")
    private String classId;

    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @ApiModelProperty(value = "系id")
    private String orgXiId;
    @ApiModelProperty(value = "专业id")
    private String orgId;

    @TableField(exist = false)
    @ApiModelProperty(value = "教师")
    private String username;

    @TableField(exist = false)
    @ApiModelProperty(value = "学期")
    private String termname;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程")
    private String currName;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业")
    private String orgName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系")
    private String orgXiName;

    @TableField(exist = false)
    @ApiModelProperty(value = "院")
    private String orgYuanName;


    @TableField(exist = false)
    @ApiModelProperty(value = "年级")
    private String className;

    @TableField(exist = false)
    @ApiModelProperty(value = "试卷题目")
    private List<Question> questions;

    @ApiModelProperty(value = "试卷类型")
    private Integer testPageType;

    @ApiModelProperty(value = "是否对学员开放")
    private Integer studentState;

    @ApiModelProperty(value = "考试时长")
    private Integer testTotalTime;
}
