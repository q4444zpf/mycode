package com.hbsd._3dsy.sys.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @program: nybz
 * @description: 数据字典层级Vo
 * @author: 张鹏飞
 * @create: 2019-10-25 11:33
 */
@ApiModel(value = "数据字典树形结构")
@Data
public class DictDataTreeVo implements Serializable {

    private static final long serialVersionUID = 1L;
    @ApiModelProperty(value = "数据名称")
    private String id;

    @ApiModelProperty(value = "数据名称")
    private String title;

    @ApiModelProperty(value = "数据值")
    private String value;

    @ApiModelProperty(value = "代码")
    private String code;

    @ApiModelProperty(value = "级别")
    private String dictLevel;

    @ApiModelProperty(value = "父级Id")
    private String parentId;

    @ApiModelProperty(value = "父级Code")
    private String parentCode;

    @ApiModelProperty(value = "父级名称")
    private String parentTitle;

    @ApiModelProperty(value = "子节点")
    private List<DictDataTreeVo> children;

    @ApiModelProperty(value = "父级显示Id")
    private String parentViewId;
}
