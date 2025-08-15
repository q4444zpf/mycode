package com.hbsd._3dsy.t.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.hbsd._3dsy.common.BaseEntity;
import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author zpf
 * @since 2021-05-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_dict")
@ApiModel(value="Dict对象", description="")
public class Dict extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String description;

    private BigDecimal sortOrder;

    private String title;

    private String type;


}
