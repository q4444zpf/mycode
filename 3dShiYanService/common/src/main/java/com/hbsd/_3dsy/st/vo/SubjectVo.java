package com.hbsd._3dsy.st.vo;

import lombok.Data;

@Data
public class SubjectVo {
    private String expId;
    private String title;
    private String options;
    private String userAnswer;
    private String isRight;
    private String questAns;
    private float score;
}
