package com.hbsd._3dsy.common.annotationn;

import java.lang.annotation.*;

/**
 * @program: nybz
 * @description: 忽略登录信息
 * @author: 张鹏飞
 * @create: 2019-09-15 18:33
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AuthIgnore {
}
