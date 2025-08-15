package com.hbsd._3dsy.common.vo;

import java.io.Serializable;

/**
 * @author Han Guohong
 * 请求返回参数常量类
 */
public class ResponseCode implements Serializable {

    /**
     * 请求成功code码
     */
    final public  static int SUCCESS = 20000;

    /**
     * 请求错误code码
     */
    final public static  int FAIL = 0;

    /**
     * 服务器异常code码
     */
    final  public static int ERROR = 99;

    final  public  static  int  noList=2;


    /**
     * token失效
     */
    final public static int ERROR_TOKEN = 10000;

    /**
     * 请求成功
     */
    final public static String SUCCESS_MSG = "SUCCESS";
    final public static String FAIL_MSG = "FAIL";
    final public static String ERROR_MSG = "网络异常";
    final public static String TOKEN_FALI = "token参数不正确";
}
