package com.hbsd._3dsy.common.r;

import lombok.Data;

import java.util.List;

/**
 * @program: nybz
 * @description: 返回分页数据结构
 * @author: 张鹏飞
 * @create: 2019-09-02 15:04
 */
@Data
public class ReturnPageDataList<T> {
    private List<T> items;
    private long total;
}
