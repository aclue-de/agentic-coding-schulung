package de.rewe.marketbasket.api.web;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Logs one line per HTTP request (method, path, status, duration) to the console, so the
 * Frontend → Backend round-trip is visible during development. Registered automatically
 * because it is a Filter bean.
 */
@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger("http");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        long startMs = System.currentTimeMillis();
        try {
            chain.doFilter(request, response);
        } finally {
            String query = request.getQueryString();
            String path = request.getRequestURI() + (query != null ? "?" + query : "");
            log.info("{} {} → {} ({} ms)", request.getMethod(), path, response.getStatus(),
                    System.currentTimeMillis() - startMs);
        }
    }
}
