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
 * @since 2021-07-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_comment")
@ApiModel(value="Comment对象", description="")
public class Comment extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "1：理论 2：实验")
    private Integer sourseType;

    @ApiModelProperty(value = "来源id")
    private String sourseId;

    @ApiModelProperty(value = "评论内容")
    private String contern;

    @ApiModelProperty(value = "评论id")
    private String comId;

    @ApiModelProperty(value = "1：评论 2：回复")
    private Integer comType;

    @TableField(exist = false)
    @ApiModelProperty(value = "评论人")
    private String realname;

    @TableField(exist = false)
    @ApiModelProperty(value = "学号")
    private String sno;

    @TableField(exist = false)
    @ApiModelProperty(value = "来源名")
    private String sourceName;

    @TableField(exist = false)
    @ApiModelProperty(value = "回复列表")
    private List<Comment> commentList;


}
