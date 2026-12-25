package com.omkar.filterdemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;


@Order(1)
@Component
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        Long startTime = System.currentTimeMillis();


        String requestId = UUID.randomUUID().toString();





        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;






        //loging

        System.out.println("Request method "+request.getMethod());
        System.out.println("Request content type :"+request.getContentType());
        System.out.println("Request uri :"+request.getRequestURI());
        System.out.println("Request Context Path  "+request.getContextPath());

        // set req id




         filterChain.doFilter(servletRequest,servletResponse);

        response.setHeader("Request-Id",requestId);
        System.out.println("Request id "+requestId);

         Long duration = System.currentTimeMillis()-startTime;

         // TAT finidng
        System.out.println("Total Turn around time :"+(duration/1000));

    }
}
