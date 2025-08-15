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
@TableName("st_teach_material")
@ApiModel(value="TeachMaterial对象", description="")
public class TeachMaterial extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "书名")
    private String tmName;

    @ApiModelProperty(value = "章节说明")
    private String tmRemark;

    @ApiModelProperty(value = "学期id")
    private String termId;

    @ApiModelProperty(value = "课程id")
    private String currId;

    @ApiModelProperty(value = "年级id")
    private String classId;

    @ApiModelProperty(value = "专业id")
    private String orgId;

    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @TableField(exist = false)
    @ApiModelProperty(value = "年级")
    private String className;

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
    private String orgXiname;

    @TableField(exist = false)
    @ApiModelProperty(value = "院")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "教材数量")
    private Integer jccount;



}
