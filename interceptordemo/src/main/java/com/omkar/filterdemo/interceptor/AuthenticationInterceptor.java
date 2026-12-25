package com.omkar.filterdemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

       String key  =request.getHeader("x-api-key");
       String token = request.getHeader("token");

       if(token==null || !token.equals("12345")){
         response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
         response.setContentType("application/json");
         response.getWriter().write("\n" +
                 "{\n" +
                 "    \"message\":\"User is UnAuthorized / missing token \"\n" +
                 "}");
         return false;
       }

       if(key==null || !key.equals("secret1234")){
           response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
           response.setContentType("application/json");
           response.getWriter().write("{\n" +
                   "  \"message \": \"invalid Or missing Api key \"\n" +
                   "\n" +
                   "\n" +
                   "}");
           return false;

       }


        System.out.println("U r valid user ");

return true;




    }
}
