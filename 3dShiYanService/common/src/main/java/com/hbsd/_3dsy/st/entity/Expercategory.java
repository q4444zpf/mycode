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
@TableName("st_expercategory")
@ApiModel(value="Expercategory对象", description="")
public class Expercategory extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "类别名称")
    private String ecName;


}
