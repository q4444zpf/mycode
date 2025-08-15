package com.hbsd._3dsy.common.interceptor;

import com.hbsd._3dsy.common.utils.ServiceLifeUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Slf4j
@Component
public class ServiceLifeInterceptor extends HandlerInterceptorAdapter {
    @Autowired
    private ServiceLifeUtil serviceLifeUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
    //        if (serviceLifeUtil.expired()) {
    //            throw new XbootException("服务期限已过期，请联系软件开发公司。进行升级");
    //        }

        return super.preHandle(request, response, handler);
    }

}
