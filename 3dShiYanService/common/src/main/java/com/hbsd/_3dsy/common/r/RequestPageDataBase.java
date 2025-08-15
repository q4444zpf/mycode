package com.hbsd._3dsy.common.r;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @program: nybz
 * @description: 分页查询父类
 * @author: 张鹏飞
 * @create: 2019-09-02 18:32
 */
@Data
public class RequestPageDataBase implements Serializable {

    @ApiModelProperty(value = "页号")
    private int page;

    @ApiModelProperty(value = "页面大小")
    private int limit;

    @ApiModelProperty(value = "排序字段")
    private String sort;

    @ApiModelProperty(value = "排序方式 asc/desc")
    private String order;
}
