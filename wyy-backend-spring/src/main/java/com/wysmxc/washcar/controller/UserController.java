package com.wysmxc.washcar.controller;

import com.wysmxc.washcar.dto.*;
import com.wysmxc.washcar.service.UserService;
import com.wysmxc.washcar.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserDTO>> register(@Validated @RequestBody UserRegisterDTO registerDTO) {
        ApiResponse<UserDTO> response = userService.register(registerDTO);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserDTO>> login(@Validated @RequestBody UserLoginDTO loginDTO) {
        ApiResponse<UserDTO> response = userService.login(loginDTO);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/user/profile")
    public ResponseEntity<ApiResponse<UserDTO>> getUserProfile(@RequestAttribute("userId") Long userId) {
        try {
            UserDTO userDTO = new UserDTO(userService.getUserById(userId));
            return ResponseEntity.ok(new ApiResponse<>(true, "获取用户信息成功", userDTO));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(false, "获取用户信息失败: " + e.getMessage()));
        }
    }

    @PutMapping("/user/profile")
    public ResponseEntity<ApiResponse<UserDTO>> updateUserProfile(
            @Validated @RequestBody UserUpdateDTO updateDTO) {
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

        ApiResponse<UserDTO> response = userService.updateProfile(userId, updateDTO);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PutMapping("/user/change-password")
    public ResponseEntity<ApiResponse<Void>> changePassword(
            @Validated @RequestBody ChangePasswordDTO changePasswordDTO) {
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

        ApiResponse<Void> response = userService.changePassword(userId, changePasswordDTO);
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }
}


