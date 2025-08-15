package com.hbsd._3dsy.st.vo;

import lombok.Data;

@Data
public class StepVo {
    private String expId;
    private String module;
    private String step;
    private String timeUsed;
    private String score;
    private String maxScore;
    private String repeatCount;
    private String scoringModel;
    private Boolean isRight;
    private String startTime;
    private String endTime;

}
