package com.hbsd._3dsy.annotation;

/**
 * Created by Administrator on 2018/10/13.
 */

import java.lang.annotation.*;

/**
 * 日志切面
 * Created by Administrator on 2018/5/15.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogRecord {
    String name() default "";
    String type()  default "";
}
