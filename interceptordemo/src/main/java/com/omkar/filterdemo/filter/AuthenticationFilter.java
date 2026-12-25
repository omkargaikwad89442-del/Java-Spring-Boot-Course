package com.omkar.filterdemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;


@Order(2)
@Component
public class AuthenticationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {


        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

       String token = request.getHeader("token");
       String api_key = request.getHeader("x-api-key");
       if(token == null || !token.equals("12345")){
           response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
           return;
        }

        if(api_key==null || !api_key.equals("secret1234")){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
           response.getWriter().write("{\n" +
                   "  \"message \": \"invalid Or missing Api key \"\n" +
                   "\n" +
                   "\n" +
                   "}");

            return;
        }

        System.out.println("User is Authorized and request can bee proceed ");
        filterChain.doFilter(servletRequest,servletResponse);









    }
}
