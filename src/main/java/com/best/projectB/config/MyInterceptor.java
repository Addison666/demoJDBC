package com.best.projectB.config;

import com.best.projectB.utils.JwtTokenUtil;
import com.best.projectB.utils.UserContext;
import com.best.projectB.utils.UserInfo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

public class MyInterceptor implements HandlerInterceptor {


    private Map mapRole;

    public MyInterceptor(Map map) {
        this.mapRole = map;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String token = request.getHeader("Access_token");
        Map<String, String> map = JwtTokenUtil.getInfo(token);
        Long id = Long.valueOf(map.get("userId"));
        String username = map.get("userName");
        String role = map.get("userRole");
        String rule = (String)mapRole.get(role);
        if(rule == null) {
            throw new RuntimeException("准备报警了！");
        }

        if("/*".equals(rule)){
            UserInfo userInfo = new UserInfo();
            userInfo.setId(id);
            userInfo.setUsername(username);
            UserContext.setUser(userInfo);
            return HandlerInterceptor.super.preHandle(request, response, handler);
        }

        if(!rule.contains(request.getServletPath())){
            throw new RuntimeException("没权限访问");
        }

        UserInfo userInfo = new UserInfo();
        userInfo.setId(id);
        userInfo.setUsername(username);
        UserContext.setUser(userInfo);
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

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        UserContext.clearUser();
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
