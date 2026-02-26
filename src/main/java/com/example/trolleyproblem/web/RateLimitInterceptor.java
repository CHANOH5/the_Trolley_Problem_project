package com.example.trolleyproblem.web;

import com.example.trolleyproblem.dto.ApiError;
import com.example.trolleyproblem.service.SessionUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

@Component
public class RateLimitInterceptor implements org.springframework.web.servlet.HandlerInterceptor {
    private final long minIntervalMs;
    private final ObjectMapper objectMapper;

    public RateLimitInterceptor(RateLimitProperties properties, ObjectMapper objectMapper) {
        this.minIntervalMs = properties.minIntervalMs();
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        if (!"POST".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        HttpSession session = request.getSession();
        long now = System.currentTimeMillis();
        Object last = session.getAttribute(SessionUtil.ATTR_LAST_REQ_AT);
        if (last instanceof Long) {
            long diff = now - (Long) last;
            if (diff < minIntervalMs) {
                response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
                response.setContentType(MediaType.APPLICATION_JSON_VALUE);
                ApiError error = new ApiError("RATE_LIMIT", "요청이 너무 빠릅니다. 잠시 후 다시 시도해주세요.");
                response.getWriter().write(objectMapper.writeValueAsString(error));
                return false;
            }
        }
        session.setAttribute(SessionUtil.ATTR_LAST_REQ_AT, now);
        return true;
    }
}
