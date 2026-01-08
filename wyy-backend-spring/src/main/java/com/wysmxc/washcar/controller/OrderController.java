package com.wysmxc.washcar.controller;

import com.wysmxc.washcar.dto.*;
import com.wysmxc.washcar.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private com.wysmxc.washcar.service.UserService userService;

    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<List<OrderDTO>>> getOrders() {
        // 从SecurityContext获取用户ID
        org.springframework.security.core.Authentication authentication =
            org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getPrincipal() == null) {
            return ResponseEntity.status(401).body(new ApiResponse<>(false, "用户未认证"));
        }

        Long userId = null;
        try {
            // 从Spring Security的UserDetails中获取用户名，然后查询用户ID
            Object principal = authentication.getPrincipal();
            String username = null;

            if (principal instanceof org.springframework.security.core.userdetails.User) {
                username = ((org.springframework.security.core.userdetails.User) principal).getUsername();
            } else if (principal instanceof String) {
                username = (String) principal;
            }

            if (username != null) {
                // 通过用户名查询用户ID
                com.wysmxc.washcar.entity.User user = userService.getUserByUsername(username);
                if (user != null) {
                    userId = user.getId();
                }
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, "无法获取用户ID"));
        }

        if (userId == null) {
            return ResponseEntity.status(401).body(new ApiResponse<>(false, "用户未认证"));
        }

        ApiResponse<List<OrderDTO>> response = orderService.getUserOrders(userId);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/orders")
    public ResponseEntity<ApiResponse<OrderDTO>> createOrder(
            @Validated @RequestBody OrderCreateDTO createDTO) {
        System.out.println("OrderController - createOrder method called!");
        System.out.println("OrderController - createDTO: " + createDTO);

        // 从SecurityContext获取用户ID
        System.out.println("OrderController - Getting authentication from SecurityContext...");
        org.springframework.security.core.Authentication authentication =
            org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        System.out.println("OrderController - Authentication retrieved: " + authentication);

        if (authentication == null || authentication.getPrincipal() == null) {
            return ResponseEntity.status(401).body(new ApiResponse<>(false, "用户未认证"));
        }

        Long userId = null;
        try {
            // 从Spring Security的UserDetails中获取用户名，然后查询用户ID
            Object principal = authentication.getPrincipal();
            String username = null;

            if (principal instanceof org.springframework.security.core.userdetails.User) {
                username = ((org.springframework.security.core.userdetails.User) principal).getUsername();
                System.out.println("OrderController - Got username from UserDetails: " + username);
            } else if (principal instanceof String) {
                username = (String) principal;
                System.out.println("OrderController - Got username from String: " + username);
            } else {
                System.out.println("OrderController - Unknown principal type: " + principal.getClass().getName());
            }

            if (username != null) {
                // 通过用户名查询用户ID
                com.wysmxc.washcar.entity.User user = userService.getUserByUsername(username);
                if (user != null) {
                    userId = user.getId();
                    System.out.println("OrderController - Found userId: " + userId);
                }
            }
        } catch (Exception e) {
            System.err.println("OrderController - Error getting userId: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, "无法获取用户ID"));
        }

        if (userId == null) {
            System.out.println("OrderController - userId is null");
            return ResponseEntity.status(401).body(new ApiResponse<>(false, "用户未认证"));
        }

        System.out.println("OrderController - createOrder called with userId: " + userId);
        try {
            ApiResponse<OrderDTO> response = orderService.createOrder(userId, createDTO);
            System.out.println("OrderController - OrderService returned: " + response);
            if (response.isSuccess()) {
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.badRequest().body(response);
            }
        } catch (Exception e) {
            System.err.println("OrderController - Exception in createOrder: " + e.getMessage());
            e.printStackTrace();
            throw e; // 重新抛出异常，让全局异常处理器处理
        }
    }

    @PutMapping("/orders/{orderId}/status")
    public ResponseEntity<ApiResponse<OrderDTO>> updateOrderStatus(
            @PathVariable Long orderId,
            @Validated @RequestBody OrderStatusDTO statusDTO) {
        // 从SecurityContext获取用户ID
        org.springframework.security.core.Authentication authentication =
            org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getPrincipal() == null) {
            return ResponseEntity.status(401).body(new ApiResponse<>(false, "用户未认证"));
        }

        Long userId = null;
        try {
            // 从Spring Security的UserDetails中获取用户名，然后查询用户ID
            Object principal = authentication.getPrincipal();
            String username = null;

            if (principal instanceof org.springframework.security.core.userdetails.User) {
                username = ((org.springframework.security.core.userdetails.User) principal).getUsername();
            } else if (principal instanceof String) {
                username = (String) principal;
            }

            if (username != null) {
                // 通过用户名查询用户ID
                com.wysmxc.washcar.entity.User user = userService.getUserByUsername(username);
                if (user != null) {
                    userId = user.getId();
                }
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, "无法获取用户ID"));
        }

        if (userId == null) {
            return ResponseEntity.status(401).body(new ApiResponse<>(false, "用户未认证"));
        }

        ApiResponse<OrderDTO> response = orderService.updateOrderStatus(userId, orderId, statusDTO);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @DeleteMapping("/orders/{orderId}")
    public ResponseEntity<ApiResponse<Void>> deleteOrder(
            @PathVariable Long orderId) {
        // 从SecurityContext获取用户ID
        org.springframework.security.core.Authentication authentication =
            org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getPrincipal() == null) {
            return ResponseEntity.status(401).body(new ApiResponse<>(false, "用户未认证"));
        }

        Long userId = null;
        try {
            // 从Spring Security的UserDetails中获取用户名，然后查询用户ID
            Object principal = authentication.getPrincipal();
            String username = null;

            if (principal instanceof org.springframework.security.core.userdetails.User) {
                username = ((org.springframework.security.core.userdetails.User) principal).getUsername();
            } else if (principal instanceof String) {
                username = (String) principal;
            }

            if (username != null) {
                // 通过用户名查询用户ID
                com.wysmxc.washcar.entity.User user = userService.getUserByUsername(username);
                if (user != null) {
                    userId = user.getId();
                }
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, "无法获取用户ID"));
        }

        if (userId == null) {
            return ResponseEntity.status(401).body(new ApiResponse<>(false, "用户未认证"));
        }

        ApiResponse<Void> response = orderService.deleteOrder(userId, orderId);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
}

