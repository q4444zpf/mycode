package com.hbsd._3dsy.st.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.hbsd._3dsy.common.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.Date;

/**
 * <p>
 * 学生信息表
 * </p>
 *
 * @author zpf
 * @since 2021-07-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("st_student")
@ApiModel(value="Student对象", description="学生信息表")
public class Student extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "信息状态")
    private Integer state;

    @ApiModelProperty(value = "用户名")
    private String username;

    @ApiModelProperty(value = "密码")
    private String password;

    @ApiModelProperty(value = "昵称")
    @TableField("nickName")
    private String nickName;

    @ApiModelProperty(value = "真实姓名")
    private String realname;

    @ApiModelProperty(value = "手机号")
    private String phone;

    @ApiModelProperty(value = "头像")
    private String photo;

    @ApiModelProperty(value = "学校")
    private String orgId;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "性别")
    private Integer sex;

    @ApiModelProperty(value = "个人签名")
    private String personSign;

    @ApiModelProperty(value = "学号")
    private String sno;

    @ApiModelProperty(value = "年级")
    private String classId;

    @ApiModelProperty(value = "专业")
    private String proId;

    @ApiModelProperty(value = "学期id")
    private String teamId;

    @ApiModelProperty(value = "院id")
    private String orgYuanId;

    @ApiModelProperty(value = "系id")
    private String orgXiId;

    @ApiModelProperty(value = "ticket")
    private String ticket;

    @ApiModelProperty(value = "token")
    private String token;

    @ApiModelProperty(value = "是否是ilab用户")
    private Integer isIlab;

    @ApiModelProperty(value = "token过期时间")
    private Date expiresTime;

    @ApiModelProperty(value = "单位名称")
    private String  unitName;

    @ApiModelProperty(value = "登录时间")
    private Date  loginTime;

    @ApiModelProperty(value = "实验名称")
    private String experName;

    @ApiModelProperty(value = "是否在线")
    private Integer  isLogin;

    @ApiModelProperty(value = "视频地址")
    private String  vedioUrl;

    @ApiModelProperty(value = "是否观摩")
    private Integer  vedioState;

    @ApiModelProperty(value = "VR甲肝流调时长")
    private float  duration1;

    @ApiModelProperty(value = "VR食物中毒时长")
    private float  duration2;

    @ApiModelProperty(value = "VR洪涝灾害流调时长")
    private float  duration3;

    @ApiModelProperty(value = "VR鼠疫疫情流调时长")
    private float  duration4;

    @ApiModelProperty(value = "VR甲肝流调分数")
    private float  score1;

    @ApiModelProperty(value = "VR食物中毒分数")
    private float  score2;

    @ApiModelProperty(value = "VR洪涝灾害流调分数")
    private float  score3;

    @ApiModelProperty(value = "VR鼠疫疫情流调分数")
    private float  score4;

    @ApiModelProperty(value = "场景编辑权限")
    private int  editState;

    @ApiModelProperty(value = "科谱系统权限")
    private int  gmState;

    @TableField(exist = false)
    @ApiModelProperty(value = "确认密码")
    private String rePwd;

    @TableField(exist = false)
    @ApiModelProperty(value = "旧密码")
    private String oldPwd;

    @TableField(exist = false)
    @ApiModelProperty(value = "院名")
    private String orgYuanName;

    @TableField(exist = false)
    @ApiModelProperty(value = "系名")
    private String orgXiName;

    @TableField(exist = false)
    @ApiModelProperty(value = "专业名")
    private String orgName;

    @TableField(exist = false)
    @ApiModelProperty(value = "课程名")
    private String termname;

    @TableField(exist = false)
    @ApiModelProperty(value = "年级名")
    private String className;

    @TableField(exist = false)
    @ApiModelProperty(value = "验证码")
    private String code;

}
