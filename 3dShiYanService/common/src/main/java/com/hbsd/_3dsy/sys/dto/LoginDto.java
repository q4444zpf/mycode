package com.hbsd._3dsy.sys.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @program: nybz
 * @description: 登录信息
 * @author: 张鹏飞
 * @create: 2019-09-15 17:31
 */
@Data
@ApiModel(value = "登录信息", description = "登录信息")
public class LoginDto {
    @ApiModelProperty(value = "用户名")
    private String username;
    @ApiModelProperty(value = "密码")
    private String password;
}
