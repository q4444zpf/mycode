package com.hbsd._3dsy.st.vo;

import lombok.Data;

/**
 * Created by Administrator on 2021-09-04.
 */
@Data
public class StepInfo {
    //实验步骤序号
    private Integer seq;
    //步骤名称：20字以内
    private String title;
    private Long startTime;
    private Long endTime;
    private Integer timeUsed;
    //实验步骤合理用时：单位秒
    private Integer expectTime;
    ////实验步骤满分：0 ~100，百分制
    private Double maxScore;
    ////实验步骤得分：0 ~100，百分制
    private Double score;
    //实验步骤操作次数
    private Integer repeatCount;
    ////步骤评价：200字以内
    private String evaluation;
    //考察点：200字以内
    private String scoringModel;
    //备注：200字以内
    private String remarks;

}
