package com.omkar.filterdemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthorizationInterceptor implements HandlerInterceptor {


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String role = request.getHeader("role");

        if(role==null || !role.equalsIgnoreCase("admin")){

            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("{\n" +
                    "    \"message\":\"U r not allowed to perform this operation \"\n" +
                    "}");
            response.setContentType("application/json");
            return false;


        }
        System.out.println("U r allowed to do this ");

      return  true;


    }
}
