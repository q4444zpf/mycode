package com.hbsd._3dsy.sys.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
public class MessageVo {
    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "标题")
    private String title;

    @ApiModelProperty(value = "内容")
    private String messageContent;

    @ApiModelProperty(value = "消息类型(1通知、2流程、3邮件、4预警、5系统消息)")
    private String type;

    @ApiModelProperty(value = "发送指定用户id")
    private String userId;

    @ApiModelProperty(value = "小区信息标识")
    private String xqxxbz;

    @ApiModelProperty(value = "是否已读")
    private String isRead;

    @TableField(exist = false)
    @ApiModelProperty(value = "未读数量")
    private String number;

    @TableField(exist = false)
    @ApiModelProperty(value = "民警名称")
    private String mc;

    @TableField(exist = false)
    @ApiModelProperty(value = "管辖区名称")
    private String xqxxbzName;

    @TableField(exist = false)
    @ApiModelProperty(value = "总数量")
    private String allNumber;
    private String xqmc;
    private String reslut;
    @CreatedDate
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;
}
