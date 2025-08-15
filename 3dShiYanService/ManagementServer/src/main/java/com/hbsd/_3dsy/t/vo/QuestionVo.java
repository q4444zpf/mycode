package com.hbsd._3dsy.t.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class QuestionVo {

    // 题目内容
    @ExcelProperty(index = 0)
    private String subjectName;
    // 题目内容
    @ExcelProperty(index = 1)
    private String subjectContent;

    // 选项A
    @ExcelProperty(index = 2)
    private String answerA;

    // 选项B
    @ExcelProperty(index = 3)
    private String answerB;

    // 选项C
    @ExcelProperty(index = 4)
    private String answerC;

    // 选项D
    @ExcelProperty(index = 5)
    private String answerD;

    // 答案
    @ExcelProperty(index = 6)
    private String answer;

    // 类型(0单选、1多选)
    @ExcelProperty(index = 7)
    private String type;

    // 解析
    @ExcelProperty(index = 8)
    private String analysis;

    // 是否对学员开放
    @ExcelProperty(index = 9)
    private String state;

}
