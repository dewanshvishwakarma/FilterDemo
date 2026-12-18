package com.DV.FilterDemo.Filters;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
@Order(2)
public class LoggingFilter  implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {


        Long StratTime=System.currentTimeMillis();
//        System.out.println("request enter in the logging filter");
//
//        filterChain.doFilter(servletRequest,servletResponse);
//
//        System.out.println("request exiting in logging filter");




//        logging purpose

        HttpServletRequest httpRequest=(HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse=(HttpServletResponse) servletResponse;



        String uuid= UUID.randomUUID().toString(); // a unique id for each request
        httpServletResponse.setHeader("X-Request-ID", uuid);


        System.out.println("incoming Request " + httpRequest.getMethod() + "  " + httpRequest.getRequestURI());



        try {

        filterChain.doFilter(servletRequest,servletResponse);
        }finally {

        Long duration=System.currentTimeMillis()-StratTime;


        System.out.println();
        // Response status log
        System.out.println("Response status:" + httpServletResponse.getStatus());

        System.out.println("API response time " + " " + duration) ;

        }
    }
}
