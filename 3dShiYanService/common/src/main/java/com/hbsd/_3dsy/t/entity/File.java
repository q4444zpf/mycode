package com.hbsd._3dsy.t.entity;

import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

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
 * @author zpf
 * @since 2021-05-28
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("t_file")
@ApiModel(value="File对象", description="")
public class File extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String updateBy;

    private Date updateTime;

    private String name;

    private Long fileSize;

    private String type;

    @ApiModelProperty(value = "文件种类，默认为系统附件，1为文件留存")
    private String fclass;

    private String url;

    @ApiModelProperty(value = "所属文件夹")
    private String folderId;

    private String fKey;

    private Integer location;


}
