package com.DV.FilterDemo.Filters;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoggingFilter  implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {
//        System.out.println("request enter in the logging filter");
//
//        filterChain.doFilter(servletRequest,servletResponse);
//
//        System.out.println("request exiting in logging filter");




//        logging

        HttpServletRequest httpRequest=(HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse=(HttpServletResponse) servletResponse;

        System.out.println("incoming Request " + httpRequest.getMethod() + "  " + httpRequest.getRequestURI());

        filterChain.doFilter(servletRequest,servletResponse);


        System.out.println();


        // Response status log
        System.out.println("Response status:" + httpServletResponse.getStatus()filter
        );

    }
}
