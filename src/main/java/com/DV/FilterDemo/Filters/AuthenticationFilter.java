package com.DV.FilterDemo.Filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(1)
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) servletRequest;

        HttpServletResponse httpResponse =
                (HttpServletResponse) servletResponse;

        String token = httpRequest.getHeader("token");

        // Authentication check
        if (token == null || !token.equals("123456")) {

            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            httpResponse.getWriter().write("Unauthorized Access!");

            return;
        }

        // Authentication successful
        filterChain.doFilter(servletRequest, servletResponse);
    }
}