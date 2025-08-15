package com.hbsd._3dsy.sys.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *@ClassName NoPublicLoginVo
 *@Description
 *@Author Hzy
 *@Date 2021-03-31 10:26
 *@Version 1.0
 */
@Data
public class NoPublicLoginVo {


    @ApiModelProperty(value = "账号")
    private String userAccount;
    @ApiModelProperty(value = "密码")
    private String password;
    @ApiModelProperty(value = "open_id")
    private String openId;
}
