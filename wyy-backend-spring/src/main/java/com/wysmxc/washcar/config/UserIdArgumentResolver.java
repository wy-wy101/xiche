package com.wysmxc.washcar.config;

import com.wysmxc.washcar.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

@Component
public class UserIdArgumentResolver implements HandlerMethodArgumentResolver {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.getParameterAnnotation(RequestAttribute.class) != null &&
               parameter.getParameterType().equals(Long.class) &&
               "userId".equals(parameter.getParameterAnnotation(RequestAttribute.class).value());
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest, WebDataBinderFactory binderFactory) throws Exception {

        HttpServletRequest request = (HttpServletRequest) webRequest.getNativeRequest();
        String authHeader = request.getHeader("Authorization");

        System.out.println("UserIdResolver - URL: " + request.getRequestURI());
        System.out.println("UserIdResolver - Auth header: " + (authHeader != null ? "present" : "missing"));

        // Try to get user ID from JWT token first
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            System.out.println("UserIdResolver - Token: " + token.substring(0, Math.min(20, token.length())) + "...");
            try {
                Long userId = jwtUtil.getUserIdFromToken(token);
                System.out.println("UserIdResolver - User ID from token: " + userId);
                return userId;
            } catch (Exception e) {
                System.err.println("UserIdResolver - JWT parse failed: " + e.getMessage());
                throw new RuntimeException("Invalid JWT token: " + e.getMessage());
            }
        }

        // Fallback: get from SecurityContext
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() != null) {
            System.out.println("UserIdResolver - Getting from SecurityContext");
            Object principal = authentication.getPrincipal();
            if (principal instanceof String) {
                try {
                    Long userId = Long.parseLong((String) principal);
                    System.out.println("UserIdResolver - User ID from context: " + userId);
                    return userId;
                } catch (NumberFormatException e) {
                    System.err.println("UserIdResolver - Cannot convert principal to Long: " + principal);
                }
            }
        }

        System.err.println("UserIdResolver - Cannot get user ID");
        throw new RuntimeException("Cannot get user ID, please ensure you are logged in");
    }
}
