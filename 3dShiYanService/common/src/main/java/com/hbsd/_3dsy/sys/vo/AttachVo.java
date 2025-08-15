package com.hbsd._3dsy.sys.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
public class AttachVo implements Serializable {

    @ApiModelProperty(value = "id")
    private String id;

    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "是否删除")
    private Integer deleted;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "小区id")
    private String communityId;

    @ApiModelProperty(value = "楼栋id")
    private String buildId;

    @ApiModelProperty(value = "建筑类型：1楼栋，2门口")
    private String buildType;

    @ApiModelProperty(value = "是否显示")
    private Integer visible;

    @ApiModelProperty(value = "实体化数组")
    private String coordinates;

    @ApiModelProperty(value = "数组类型")
    private String coordinatesType;

    @ApiModelProperty(value = "实体化类型")
    private String type;

    @ApiModelProperty(value = "轮廓是否透明0到1")
    private Float strokeOpacity;

    @ApiModelProperty(value = "实体化标题")
    private String title;

    @ApiModelProperty(value = "实体化名称")
    private String dthmc;

    @ApiModelProperty(value = "填充颜色")
    private String fill;

    @ApiModelProperty(value = "填写颜色透明0到1")
    private Float fillOpacity;

    @ApiModelProperty(value = "鼠标滑动颜色")
    private String stroke;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "经度")
    private String lon;

    @ApiModelProperty(value = "纬度")
    private String lat;

    @ApiModelProperty(value = "高度")
    private String height;

    @ApiModelProperty(value = "补充高度，单位米")
    private Integer bcgd;

    @ApiModelProperty(value = "补充纬度度")
    private String bcwd;

    @ApiModelProperty(value = "补充经度度")
    private String bcjd;

    @ApiModelProperty(value = "补充x旋转量")
    private String bcx;

    @ApiModelProperty(value = "补充y旋转量")
    private String bcy;


    @TableField(exist = false)
    @ApiModelProperty(value = "楼栋编号")
    private String ldbh;


    @TableField(exist = false)
    @ApiModelProperty(value = "楼栋名称")
    private String mc;


    @TableField(exist = false)
    @ApiModelProperty(value = "小区名称")
    private String xqmc;

}
