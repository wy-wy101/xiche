package com.wysmxc.washcar.service;

import com.wysmxc.washcar.dto.*;
import com.wysmxc.washcar.entity.User;
import com.wysmxc.washcar.repository.UserRepository;
import com.wysmxc.washcar.util.JwtUtil;
import com.wysmxc.washcar.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordUtil passwordUtil;

    @Autowired
    private JwtUtil jwtUtil;

    @Transactional
    public ApiResponse<UserDTO> register(UserRegisterDTO registerDTO) {
        try {
            // 检查手机号是否已存在
            if (userRepository.existsByPhone(registerDTO.getPhone())) {
                return new ApiResponse<>(false, "手机号已被注册");
            }

            // 检查邮箱是否已存在
            if (userRepository.existsByEmail(registerDTO.getEmail())) {
                return new ApiResponse<>(false, "邮箱已被注册");
            }

            // 创建新用户
            User user = new User();
            user.setUsername(registerDTO.getUsername());
            user.setPassword(passwordUtil.hashPassword(registerDTO.getPassword()));
            user.setGender(User.Gender.valueOf(registerDTO.getGender()));
            user.setPhone(registerDTO.getPhone());
            user.setEmail(registerDTO.getEmail());

            user = userRepository.save(user);

            // 生成JWT Token
            String token = jwtUtil.generateToken(user.getId());

            UserDTO userDTO = new UserDTO(user);
            return new ApiResponse<>(true, "注册成功", userDTO, token);

        } catch (Exception e) {
            throw new RuntimeException("注册失败: " + e.getMessage());
        }
    }

    public ApiResponse<UserDTO> login(UserLoginDTO loginDTO) {
        try {
            // 查找用户
            Optional<User> userOpt = userRepository.findByUsername(loginDTO.getUsername());
            if (userOpt.isEmpty()) {
                return new ApiResponse<>(false, "用户名或密码错误");
            }

            User user = userOpt.get();

            // 验证密码
            if (!passwordUtil.verifyPassword(loginDTO.getPassword(), user.getPassword())) {
                return new ApiResponse<>(false, "用户名或密码错误");
            }

            // 生成JWT Token
            String token = jwtUtil.generateToken(user.getId());

            UserDTO userDTO = new UserDTO(user);
            return new ApiResponse<>(true, "登录成功", userDTO, token);

        } catch (Exception e) {
            return new ApiResponse<>(false, "登录失败: " + e.getMessage());
        }
    }

    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
    }

    @Transactional
    public ApiResponse<UserDTO> updateProfile(Long userId, UserUpdateDTO updateDTO) {
        try {
            User user = getUserById(userId);

            // 更新字段
            if (updateDTO.getUsername() != null) {
                user.setUsername(updateDTO.getUsername());
            }

            if (updateDTO.getGender() != null) {
                user.setGender(User.Gender.valueOf(updateDTO.getGender()));
            }

            // 更新手机号（需要校验唯一性）
            if (updateDTO.getPhone() != null) {
                if (!user.getPhone().equals(updateDTO.getPhone()) &&
                    userRepository.existsByPhone(updateDTO.getPhone())) {
                    return new ApiResponse<>(false, "手机号已被其他用户使用");
                }
                user.setPhone(updateDTO.getPhone());
            }

            // 更新邮箱（需要校验唯一性）
            if (updateDTO.getEmail() != null) {
                if (!user.getEmail().equals(updateDTO.getEmail()) &&
                    userRepository.existsByEmail(updateDTO.getEmail())) {
                    return new ApiResponse<>(false, "邮箱已被其他用户使用");
                }
                user.setEmail(updateDTO.getEmail());
            }

            user = userRepository.save(user);
            return new ApiResponse<>(true, "用户信息更新成功", new UserDTO(user));

        } catch (Exception e) {
            throw new RuntimeException("更新用户信息失败: " + e.getMessage());
        }
    }

    @Transactional
    public ApiResponse<Void> changePassword(Long userId, ChangePasswordDTO changePasswordDTO) {
        try {
            User user = getUserById(userId);

            // 验证旧密码
            if (!passwordUtil.verifyPassword(changePasswordDTO.getOldPassword(), user.getPassword())) {
                return new ApiResponse<>(false, "旧密码错误");
            }

            // 更新密码
            user.setPassword(passwordUtil.hashPassword(changePasswordDTO.getNewPassword()));
            userRepository.save(user);

            return new ApiResponse<>(true, "密码修改成功");

        } catch (Exception e) {
            throw new RuntimeException("密码修改失败: " + e.getMessage());
        }
    }
}


