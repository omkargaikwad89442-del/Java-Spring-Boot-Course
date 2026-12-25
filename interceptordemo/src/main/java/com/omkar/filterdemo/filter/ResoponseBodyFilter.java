package com.omkar.filterdemo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;

@Component
@Order(1)
public class ResoponseBodyFilter  implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {




        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;






        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setHeader("requestid","372917992hdhhjh");
        response.setContentType("application/bson");

        ContentCachingResponseWrapper wrapper = new ContentCachingResponseWrapper(response);

        filterChain.doFilter(servletRequest,wrapper);
        byte[] originalBody = wrapper.getContentAsByteArray();


        String origialBodyString = new String(originalBody);


        String modifiedBody = """
                {
                  "original body ": %s,
                  "message":"body has been modifed "
               
                }
                
                
                """.formatted(origialBodyString);


        wrapper.setHeader("requestid","56");
        wrapper.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        wrapper.setContentType("application/son");



        wrapper.resetBuffer();

        wrapper.getWriter().write(modifiedBody);
        wrapper.copyBodyToResponse();

    }
}
