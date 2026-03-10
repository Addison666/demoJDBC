package com.best.projectB.config;

import com.best.projectB.utils.JwtTokenUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

public class MyInterceptor implements HandlerInterceptor {


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Access_token");
        JwtTokenUtil.validateToken(token);
        return HandlerInterceptor.super.preHandle(request, response, handler);
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        Object obj = request.getParameter("id");
        String token = request.getHeader("Access_token");
        Map<String, String> map = JwtTokenUtil.getInfo(token);
        String username = map.get("userName");
        System.out.println("用户："+username + "操作id："+obj);
        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
    }

}
