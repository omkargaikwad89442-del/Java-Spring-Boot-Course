package com.omkar.filterdemo.interceptor;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoggingInterceptor implements HandlerInterceptor {


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        System.out.println("prehandle method called ");
// login logic

        System.out.println("Log started ");
        System.out.println("Request method :"+request.getMethod());
        System.out.println("Request Content type :"+request.getContentType());
        System.out.println("Request URI :"+request.getRequestURI());
        System.out.println("Request Query params :"+request.getQueryString());
        System.out.println("Request Ip address "+request.getRemoteAddr());

        if(handler instanceof HandlerMethod ){
            HandlerMethod method = (HandlerMethod)handler;

            System.out.println("Request controller :"+method.getBeanType().getName());
            System.out.println("Request method of controller:"+method.getMethod());



        }


        System.out.println("Log completed ");


        return true ;

    }

}
