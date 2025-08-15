package com.hbsd._3dsy.annotation;


import com.hbsd._3dsy.common.utils.IPUtil;
import com.hbsd._3dsy.common.utils.SecurityUtil;
import com.hbsd._3dsy.st.entity.Operationlog;
import com.hbsd._3dsy.st.service.impl.OperationlogServiceImpl;
import com.hbsd._3dsy.sys.entity.User;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.UUID;

/**
 * Created by Administrator on 2018/10/13.
 */
@Component
@Aspect
public class LogRecordAop {

    @Resource
    SecurityUtil securityUtil;

    @Autowired
    OperationlogServiceImpl operationlogService;


    @Pointcut("@annotation(LogRecord)")
    public void executeService() {

    }

    @Around("executeService()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        try {
            // 1. HttpServletRequest
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) requestAttributes;
            HttpServletRequest request = servletRequestAttributes.getRequest();

            // 2. 实例化日志实体
            Operationlog record = new Operationlog();
            record.setRemark(request.getRequestURL().toString());        // 保存调起接口
            String ip = IPUtil.getIpAddr(request);
            record.setLoginIp(ip);                                       // 保存调起客户端IP
            record.setCreateTime(new Date());                            // 调起时间

            // ---------------- 读取 切面传入信息------------------------------------------------------------
            //类名
            String simpleName = point.getTarget().getClass().getSimpleName();
            //方法名
            String methodName = point.getSignature().getName();
            //方法的详细包名
            String methodpath = point.getSignature().getDeclaringTypeName();
            // 传入参数
            MethodSignature methodSignature = (MethodSignature) point.getSignature();
            String[] parameterNames = methodSignature.getParameterNames();
            StringBuffer str = new StringBuffer();
            if (parameterNames != null) {
                String params = "";
                Object[] param = point.getArgs();
                // 反射得到目标类
                Class targetClass = Class.forName(methodpath);
                // 反射得到目标类的所有方法
                Method[] methods = targetClass.getMethods();
                String doType = ""; // 类型
                String doName = "";  // 切面备注内容
                for (Method method : methods) {
                    if (method.getName().equals(methodName)) {
                        Class[] clazzs = method.getParameterTypes();
                        if (clazzs.length == param.length) {
                            //方法上的注解内容提取
                            doType = method.getAnnotation(LogRecord.class).type();
                            doName = method.getAnnotation(LogRecord.class).name().toString();
                            break;
                        }
                    }
                }
                if (param.length > 0) {
                    // 获取当前登录账号信息
                    User scUser = securityUtil.getCurrUser();
                    if (scUser != null) {
                        if (doType.equals("1")) {
                            record.setLogtype(1);
                        } else {
                            record.setLogtype(2);
                        }
                        record.setId(UUID.randomUUID().toString().replace("-", ""));
                        record.setCreater(scUser.getId());
                        record.setUserName(scUser.getUsername());
                        record.setRealName(scUser.getRealName());
                        record.setContent(doName);

                        operationlogService.save(record);
                    } else {
                        record.setLogtype(2);
                        record.setContent("调用非登录接口：" + doName);
                        operationlogService.save(record);
                    }
                }
                //                System.out.println("保存"+str.toString());
                Object result = point.proceed();
                return result;
            } else {
                Object result = point.proceed();
                return result;
            }
        } catch (Exception e) {
            Object result = point.proceed();
            return result;
        }
    }
}
