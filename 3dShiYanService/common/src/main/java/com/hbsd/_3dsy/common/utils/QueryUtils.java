package com.hbsd._3dsy.common.utils;

import org.apache.commons.lang3.StringUtils;

/**
 * Created by Administrator on 2018/5/8.
 */
public class QueryUtils {

    /**
     * 获取排序字符串
     * @param orderSort
     * @param orderPropertyName
     * @return
     */
    public static String getOrderStr(String orderSort, String orderPropertyName){
        StringBuffer orderSb = new StringBuffer("");
        orderSb.append(orderPropertyName);
        if(StringUtils.isNotBlank(orderSort)){
            orderSb.append(" ");
            orderSb.append(orderSort);
        }else{
            orderSb.append(" desc");
        }
        return orderSb.toString();
    }

    /**
     * 判断是否需要分页加载
     * @param page
     * @param limit
     * @return
     */
    public static boolean isPageLoad(String page, String limit){
        if(page != null && !page.equals("0") && limit != null && !limit.equals("0")){
            return true;
        }
        return false;
    }
}
