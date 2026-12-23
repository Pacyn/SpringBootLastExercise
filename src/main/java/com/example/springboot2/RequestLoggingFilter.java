package com.example.springboot2;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 10)
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return request.getRequestURI().startsWith("/h2-console");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        long start = System.nanoTime();
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String query = request.getQueryString();
        String fullPath = query != null ? uri + "?" + query : uri;
        String ip = request.getRemoteAddr();
        String userAgent = request.getHeader("User-Agent");

        try {
            filterChain.doFilter(request, response);
        } finally {
            long durationMs = (System.nanoTime() - start) / 1_000_000;
            int status = response.getStatus();

            if (status >= 500) {
                log.error("ACCESS {} {} status={} durationMs={} ip={} ua=\"{}\"",
                        method, fullPath, status, durationMs, ip, userAgent);
            } else if (status >= 400) {
                log.warn("ACCESS {} {} status={} durationMs={} ip={} ua=\"{}\"",
                        method, fullPath, status, durationMs, ip, userAgent);
            } else {
                log.info("ACCESS {} {} status={} durationMs={} ip={} ua=\"{}\"",
                        method, fullPath, status, durationMs, ip, userAgent);
            }
        }
    }
}