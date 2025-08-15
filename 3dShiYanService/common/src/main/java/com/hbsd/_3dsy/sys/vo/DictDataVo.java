package com.hbsd._3dsy.sys.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.hbsd._3dsy.common.constant.CommonConstant;
import com.hbsd._3dsy.t.entity.File;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class DictDataVo {

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "数据名称")
    private String title;

    @ApiModelProperty(value = "数据值")
    private String value;

    @ApiModelProperty(value = "排序值")
    private BigDecimal sortOrder;

    @ApiModelProperty(value = "是否启用 0启用 -1禁用")
    private Integer status = CommonConstant.STATUS_NORMAL;

    @ApiModelProperty(value = "备注")
    private String description;

    @ApiModelProperty(value = "所属字典")
    private String dictId;

    @ApiModelProperty(value = "代码")
    private String code;

    @ApiModelProperty(value = "级别")
    private Integer dictLevel;


    @ApiModelProperty(value = "父级Id")
    private String parentId;

    @ApiModelProperty(value = "父级Code")
    private String parentCode;


    @TableField(exist = false)
    @ApiModelProperty(value = "父级名称")
    private String parentTitle;

    @ApiModelProperty(value = "父级显示Id")
    private String parentViewId;


    @TableField(exist = false)
    @ApiModelProperty(value = "附件")
    private List<File> files;


    @TableField(exist = false)
    @ApiModelProperty(value = "type名称")
    private String type;

}
