package com.hbsd._3dsy.st.vo;

import lombok.Data;

import java.util.List;

/**
 * Created by Administrator on 2021-09-04.
 */
@Data
public class ExpInfo {
    //实验空间用户账号
    public  String username;
    //    //实验名称
    private  String title;
   //实验状态：1 - 完成；2 - 未完成
    private Integer  status;
    //实验成绩：0 ~100，百分制
    private Double score;
    //实验开始时间：13位时间戳
    private Long startTime;
    //实验结束时间：13位时间戳
    private Long endTime;
    //实验用时：非零整数，单位秒
    private Integer timeUsed;
    //接入平台编号：由“实验空间”分配给实验教学项目的编号
    private String appid;

    private String originId;
    //分组标识
    private String group_id;
    //分组名称
    private String group_name;
    //组里的角色
    private String role_in_group;
    //组员名称标识
    private String group_members;

    //实验步骤
    private List<StepInfo> steps;


}
