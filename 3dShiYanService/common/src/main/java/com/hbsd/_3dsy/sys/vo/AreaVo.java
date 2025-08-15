package com.hbsd._3dsy.sys.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * Created by Administrator on 2020/7/23.
 */
@Data
public class AreaVo implements Serializable {

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "父id")
    private String parentId;

    @ApiModelProperty(value = "级别")
    private Integer levelType;

    @ApiModelProperty(value = "名称")
    private String name;

    @ApiModelProperty(value = "级别路径")
    private String parentPath;

    @ApiModelProperty(value = "省")
    private String province;

    @ApiModelProperty(value = "市")
    private String city;

    @ApiModelProperty(value = "县")
    private String district;

    @ApiModelProperty(value = "街道")
    private String town;

    @ApiModelProperty(value = "拼音")
    private String pinyin;

    @ApiModelProperty(value = "简拼")
    private String jianpin;

    @ApiModelProperty(value = "首字母")
    private String firstChar;

    @ApiModelProperty(value = "城市区号")
    private String cityCode;

    @ApiModelProperty(value = "邮政编码")
    private String zipCode;

    @ApiModelProperty(value = "经度")
    private String lng;

    @ApiModelProperty(value = "维度")
    private String lat;

    @ApiModelProperty(value = "信息状态")
    private Integer state;


    @TableField(exist = false)
    @ApiModelProperty(value = "列表")
    private List<AreaVo> children;

}
