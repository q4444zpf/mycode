package com.hbsd._3dsy.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.hbsd._3dsy.common.constant.CommonConstant;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @program: nybz
 * @description: 实体类基类
 * @author: 张鹏飞
 * @create: 2019-09-02 09:28
 */
@Data
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})

public abstract class  BaseEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @ApiModelProperty(value = "ID")
    @TableId(value = "id", type = IdType.ID_WORKER_STR)
    //    private String id= String.valueOf(SnowFlakeUtil.getFlowIdInstance().nextId());
    private String id = UUID.randomUUID().toString().replace("-", "");

    @CreatedDate
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;


    @CreatedBy
    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "是否删除")
    @TableLogic
    private Integer deleted = CommonConstant.STATUS_NORMAL;

    @ApiModelProperty(value = "备注")
    private String remark;

}
