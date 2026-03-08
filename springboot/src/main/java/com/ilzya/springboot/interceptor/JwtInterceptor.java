package com.ilzya.springboot.interceptor;

import com.alibaba.fastjson.JSON;
import com.ilzya.springboot.util.JwtUtil;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class JwtInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        Map<String,Object> map = new HashMap<>();
        String token = request.getHeader("token");

        if (token == null) {
            map.put("status",401);
            map.put("message","请登录");
            returnJson(response, JSON.toJSONString(map));
            return false;
        }

        //验证 token
        if(!JwtUtil.checkSign(token)){
            map.put("status",401);
            map.put("message","状态过期,请重新登录");
            returnJson(response,JSON.toJSONString(map));
            return false;
        }

        //获取 token 中的其他数据
        Map<String, Object> info = JwtUtil.getInfo(token);
        String uuid = info.get("uuid").toString();
        if(uuid == null){
            throw new RuntimeException("token非法");
        }

        // 获取请求路径和方法
        String path = request.getRequestURI();
        Long accesslevel = Long.parseLong(info.get("accesslevel").toString());
        
        // 如果是普通用户，检查操作权限
        if(accesslevel == 2){
            // 允许的查询操作路径
            String[] allowedPaths = {
                "/emp/queryall",
                "/emp/queryed",
                "/emp/queryid",
                "/emp/page",
                "/dept/queryall",
                "/dept/page",
                "/dept/queryid",
                "/device/queryall",
                "/device/page",
                "/device/queryid"
            };
            
            boolean isAllowedPath = false;
            for(String allowedPath : allowedPaths) {
                if(path.endsWith(allowedPath)) {
                    isAllowedPath = true;
                    break;
                }
            }
            
            if(!isAllowedPath) {
                map.put("status",403);
                map.put("message","权限不足，普通用户只能查看数据");
                returnJson(response,JSON.toJSONString(map));
                return false;
            }
        }
        return true;
    }

    /**
     * 返回json，前后端分离
     * @param response
     * @param result
     */
    private void returnJson(HttpServletResponse response , String result) {
        PrintWriter writer = null;
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json; charset=utf-8");
        try {
            writer = response.getWriter();
            writer.print(result);

        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            if(writer!=null) {
                writer.close();
            }
        }
    }

}
