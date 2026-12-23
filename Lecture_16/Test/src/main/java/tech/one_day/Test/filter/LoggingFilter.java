package tech.one_day.Test.filter;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoggingFilter implements Filter {
    public void doFilter(ServletRequest request,
                  ServletResponse response,
                  FilterChain chain)
            throws IOException, ServletException{

        HttpServletRequest HttpRequest=(HttpServletRequest) request;
        System.out.println(HttpRequest.getMethod());
        System.out.println(HttpRequest.getRequestURI());

        chain.doFilter(request,response);

        HttpServletResponse HttpResponse=(HttpServletResponse) response;

        System.out.println(HttpResponse.getStatus());

    }
}
