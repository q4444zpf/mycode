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
@TableName("st_study_term")
@ApiModel(value="StudyTerm对象", description="")
public class StudyTerm extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "课程id")
    private String currId;

    @ApiModelProperty(value = "1:必修 2：选修")
    private Integer isCompulsory;

    @ApiModelProperty(value = "年级")
    private String classId;

    @ApiModelProperty(value = "学期id")
    private String termId;

    @ApiModelProperty(value = "学生id")
    private String stuId;

    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @ApiModelProperty(value = "专业id")
    private String orgId;

    @TableField(exist = false)
    @ApiModelProperty(value = "院名")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系名")
    private String orgXiName;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业名")
    private String orgName;


    @TableField(exist = false)
    @ApiModelProperty(value = "学期名")
    private String termname;

    @TableField(exist = false)
    @ApiModelProperty(value = "年级名")
    private String className;

    @TableField(exist = false)
    @ApiModelProperty(value = "学生名")
    private String realname;

    @TableField(exist = false)
    @ApiModelProperty(value = "学号")
    private String sno;


    @TableField(exist = false)
    @ApiModelProperty(value = "课程")
    private String currName;


}
