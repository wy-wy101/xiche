package com.wysmxc.washcar.config;

import com.wysmxc.washcar.entity.User;
import com.wysmxc.washcar.repository.UserRepository;
import com.wysmxc.washcar.util.JwtUtil;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter implements Filter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private UserRepository userRepository;

    public JwtAuthenticationFilter() {
        System.out.println("=== JwtAuthenticationFilter constructor called ===");
    }

    @PostConstruct
    public void init() {
        System.out.println("=== JwtAuthenticationFilter PostConstruct called ===");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        System.out.println("=== JwtAuthenticationFilter triggered for URI: " + httpRequest.getRequestURI() + " ===");

        final String authHeader = httpRequest.getHeader("Authorization");
        final String jwt;
        final Long userId;

        System.out.println("JwtAuthFilter - URI: " + httpRequest.getRequestURI());
        System.out.println("JwtAuthFilter - Auth header: " + (authHeader != null ? "present" : "missing"));

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("JwtAuthFilter - No auth header, continuing");
            filterChain.doFilter(request, response);
            return;
        }

        jwt = authHeader.substring(7);
        System.out.println("JwtAuthFilter - JWT: " + jwt.substring(0, Math.min(20, jwt.length())) + "...");

        try {
            userId = jwtUtil.getUserIdFromToken(jwt);
            System.out.println("JwtAuthFilter - User ID: " + userId);
        } catch (ExpiredJwtException e) {
            System.err.println("JwtAuthFilter - JWT expired: " + e.getMessage());
            httpResponse.setStatus(401);
            httpResponse.getWriter().write("Token expired");
            return;
        } catch (Exception e) {
            System.err.println("JwtAuthFilter - JWT parse failed: " + e.getMessage());
            httpResponse.setStatus(401);
            httpResponse.getWriter().write("Invalid token");
            return;
        }

        if (userId != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            try {
                // First, get the user entity by ID to get the username
                User user = userRepository.findById(userId).orElseThrow(() ->
                    new RuntimeException("User not found with ID: " + userId));

                // Then load user details by username
                UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
                System.out.println("JwtAuthFilter - User loaded: " + userDetails.getUsername());

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpRequest));
                SecurityContextHolder.getContext().setAuthentication(authToken);

                System.out.println("JwtAuthFilter - Auth context set");
            } catch (Exception e) {
                System.err.println("JwtAuthFilter - User load failed: " + e.getMessage());
                filterChain.doFilter(request, response);
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}

