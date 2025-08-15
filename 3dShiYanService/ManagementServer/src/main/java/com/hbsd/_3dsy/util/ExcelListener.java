package com.hbsd._3dsy.util;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;

import java.util.ArrayList;
import java.util.List;

/** 解析监听器，
 * 每解析一行会回调invoke()方法。
 * 整个excel解析结束会执行doAfterAllAnalysed()方法
 *
 *
 */
public class ExcelListener extends AnalysisEventListener {




    //自定义用于暂时存储data。
    //可以通过实例获取该值
    public static List<Object> datas = new ArrayList<Object>();
    public void invoke(Object object, AnalysisContext context) {
        System.out.println("当前行："+context.getCurrentRowNum());

        //数据存储到list，供批量处理，或后续自己业务逻辑处理。
        this.datas.add(object);
        getDatas();
    }


    public void doAfterAllAnalysed(AnalysisContext context) {
        // datas.clear();//解析结束销毁不用的资源
    }
    public static List<Object> getDatas() {
        return datas;
    }
    public static void setDatas(List<Object> staticData) {
        datas = staticData;
        System.out.println(datas);
    }
}
