package com.omkar.filterdemo.config;


import com.omkar.filterdemo.interceptor.AuthenticationInterceptor;
import com.omkar.filterdemo.interceptor.AuthorizationInterceptor;
import com.omkar.filterdemo.interceptor.LoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebAppConfig implements WebMvcConfigurer {

    private LoggingInterceptor loggingInterceptor;
    private AuthenticationInterceptor authenticationInterceptor;
    private AuthorizationInterceptor authorizationInterceptor;

    public WebAppConfig(LoggingInterceptor loggingInterceptor, AuthenticationInterceptor authenticationInterceptor,AuthorizationInterceptor authorizationInterceptor) {
        this.loggingInterceptor = loggingInterceptor;
        this.authenticationInterceptor=authenticationInterceptor;
        this.authorizationInterceptor=authorizationInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {


        registry.addInterceptor(loggingInterceptor).addPathPatterns("/api/**").order(1);

        registry.addInterceptor(authenticationInterceptor).addPathPatterns("/api/**").order(2);

   registry.addInterceptor(authorizationInterceptor).addPathPatterns("/api/admin").excludePathPatterns("/api/students");

    }








}
