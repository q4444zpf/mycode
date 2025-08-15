package com.hbsd._3dsy.st.entity;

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
@TableName("st_notice")
@ApiModel(value="Notice对象", description="")
public class Notice extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "标题")
    private String nTiltle;

    @ApiModelProperty(value = "内容")
    private String nContent;

    @ApiModelProperty(value = "接收人")
    private String resMan;

    @ApiModelProperty(value = "1：系统 2：个人")
    private Integer resType;

    @ApiModelProperty(value = "1：已读 0：未读")
    private Integer isRead;


}
