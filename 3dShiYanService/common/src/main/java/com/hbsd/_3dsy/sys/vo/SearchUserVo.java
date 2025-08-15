package com.hbsd._3dsy.sys.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @program: nybz
 * @description: 搜索用户类
 * @author: 张鹏飞
 * @create: 2019-10-21 17:54
 */
@Data
public class SearchUserVo {
    @ApiModelProperty(value = "userId")
    String userId;
    @ApiModelProperty(value = "姓名")
    String name;

    @ApiModelProperty(value = "部门Id")
    String departmentId;

    @ApiModelProperty(value = "部门Code")
    String departmentCode;

    @ApiModelProperty(value = "部门名称")
    String departmentTitle;
}
