package com.hbsd._3dsy.st.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.hbsd._3dsy.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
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
@TableName("st_experiment")
@ApiModel(value="Experiment对象", description="")
public class Experiment extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "实验类别")
    private String ecId;

    @ApiModelProperty(value = "发布时间")
    private Date pubTime;

    @ApiModelProperty(value = "实验名称")
    private String experName;

    @ApiModelProperty(value = "实验操作步数")
    private Integer operStep;

    @ApiModelProperty(value = "实验学时")
    private Float classHour;

    @ApiModelProperty(value = "实验简介")
    private String expInfo;

    @ApiModelProperty(value = "负责人")
    private String chartperson;

    @ApiModelProperty(value = "联系电话")
    private String phone;

    @ApiModelProperty(value = "vip等级限制")
    private Integer vipLimit;

    @ApiModelProperty(value = "带宽限制（Mbps)")
    @TableField("Mbps")
    private Integer Mbps;

    @ApiModelProperty(value = "同时在线上限人数")
    private Integer upperlimit;

    @ApiModelProperty(value = "缩略图")
    private String thumbnail;

    @ApiModelProperty(value = "issuerId")
    @TableField("issuerId")
    private String issuerId;

    @ApiModelProperty(value = "Secret_Key")
    @TableField("Secret_Key")
    private String secretKey;

    @ApiModelProperty(value = "Aes_Key")
    @TableField("Aes_Key")
    private String aesKey;

    @ApiModelProperty(value = "单图上传")
    @TableField("SingleImage")
    private String SingleImage;

    @ApiModelProperty(value = "简介视频")
    @TableField("Introvideo")
    private String Introvideo;

    @ApiModelProperty(value = "简介视频封面")
    @TableField("Introvideocover")
    private String Introvideocover;

    @ApiModelProperty(value = "引导视频")
    private String guidedvideo;

    @ApiModelProperty(value = "引导视频封面")
    private String guidedvideoimage;

    @ApiModelProperty(value = "实验链接")
    @TableField("Experlink")
    private String Experlink;

    @ApiModelProperty(value = "实验附件")
    @TableField("Experattach")
    private String Experattach;

    @ApiModelProperty(value = "虚仿文件上传")
    @TableField("Virtualfile")
    private String Virtualfile;

    @ApiModelProperty(value = "课程")
    private String currId;

    @ApiModelProperty(value = "评分")
    private Integer score;

    @ApiModelProperty(value = "学期id")
    private String termId;

    @ApiModelProperty(value = "年级id")
    private String classId;
    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @ApiModelProperty(value = "专业id")
    private String orgId;

    @ApiModelProperty(value = "实验项目申报书")
    private String arBook;

    @ApiModelProperty(value = "实验教学项目特色")
    private String arCharacter;

    @TableField(exist = false)
    @ApiModelProperty(value = "用户名")
    private String username;

    @TableField(exist = false)
    @ApiModelProperty(value = "实验类别")
    private String ecName;

    @TableField(exist = false)
    @ApiModelProperty(value = "年级名")
    private String className;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程名")
    private String currName;

    @TableField(exist = false)
    @ApiModelProperty(value = "学期名")
    private String termname;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业")
    private String orgName;

    @TableField(exist = false)
    @ApiModelProperty(value = "院名")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系名")
    private String orgXiName;

    @ApiModelProperty(value = "网络要求")
    private String arNet;

    @ApiModelProperty(value = "技术框架")
    private String arFrwork;

    @ApiModelProperty(value = "服务计划")
    private String arServer;

    @ApiModelProperty(value = "项目团队")
    private String arTeam;

    @ApiModelProperty(value = "推荐状态")
    private Integer isRecommend;

    @TableField(exist = false)
    @ApiModelProperty(value = "评分数")
    private Integer pfcount;

    @TableField(exist = false)
    @ApiModelProperty(value = "收藏数")
    private Integer sccount;

    @TableField(exist = false)
    @ApiModelProperty(value = "点赞数")
    private Integer dzcount;

    @TableField(exist = false)
    @ApiModelProperty(value = "评论数")
    private Integer plcount;

    @ApiModelProperty(value = "浏览数")
    private Integer viewNum;
    @TableField(exist = false)
    @ApiModelProperty(value = "实验个数")
    private Integer sycount;





}
