package com.hbsd._3dsy.base.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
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
 * @author q4444zpf
 * @since 2019-09-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@ApiModel(value="TPersonnelInformationTable对象", description="")
public class TPersonnelInformationTable extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "单位")
    @TableId(value = "department", type = IdType.ID_WORKER_STR)
    private String department;

    @ApiModelProperty(value = "职务")
    private String duty;

    @ApiModelProperty(value = "姓名")
    private String name;

    @ApiModelProperty(value = "曾用名")
    private String nameUsedBefore;

    @ApiModelProperty(value = "班级")
    private String classOrDepartment;

    @ApiModelProperty(value = "身高")
    private Integer stature;

    @ApiModelProperty(value = "警衔")
    private String policeRank;

    @ApiModelProperty(value = "体重")
    private Integer weight;

    @ApiModelProperty(value = "民族")
    private String nation;

    @ApiModelProperty(value = "手机号")
    private Integer cellphoneNumber;

    @ApiModelProperty(value = "邮编")
    private String zipCode;

    @ApiModelProperty(value = "家庭住址（家庭通信地址）")
    private String familyAddress;

    @ApiModelProperty(value = "家庭电话")
    private Integer homePhone;

    @ApiModelProperty(value = "出生年月")
    private Date birthday;

    @ApiModelProperty(value = "籍贯")
    private String nativePlace;

    @ApiModelProperty(value = "入伍时间")
    private Date enlistmentTime;

    @ApiModelProperty(value = "入党团时间")
    @TableField("time_toJoin_the_party_league")
    private Date timeTojoinThePartyLeague;

    @ApiModelProperty(value = "学历（文化程度）")
    private String education;

    @ApiModelProperty(value = "入伍地")
    private String enlistedLocal;

    @ApiModelProperty(value = "婚姻状态")
    private Integer maritalStatus;

    @ApiModelProperty(value = "立功情况")
    private String meritoriousService;

    @ApiModelProperty(value = "特长")
    private String speciality;

    @ApiModelProperty(value = "身份证")
    private String idCard;

    @ApiModelProperty(value = "义务兵（士官）证")
    private String compulsorySoldierCard;

    @ApiModelProperty(value = "枪支类型")
    private String gunsType;

    @ApiModelProperty(value = "枪号")
    private Integer gunNumber;

    @ApiModelProperty(value = "中队以上荣誉")
    private String squadronAboveHonor;

    @ApiModelProperty(value = "微信")
    private String weChat;

    @ApiModelProperty(value = "qq")
    private String qq;

    @ApiModelProperty(value = "邮箱")
    private String mailbox;

    @ApiModelProperty(value = "在内外状态")
    private Integer internalExternalStates;

    @ApiModelProperty(value = "分工（战备）")
    private String division;

    @ApiModelProperty(value = "添加人")
    private String addPeople;

    @ApiModelProperty(value = "添加时间")
    @TableField("addTime")
    private Date addTime;

    @ApiModelProperty(value = "信息状态")
    private Integer status;


}
