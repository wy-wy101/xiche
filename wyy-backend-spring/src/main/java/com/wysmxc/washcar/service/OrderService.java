package com.wysmxc.washcar.service;

import com.wysmxc.washcar.dto.*;
import com.wysmxc.washcar.entity.Order;
import com.wysmxc.washcar.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserService userService;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ApiResponse<List<OrderDTO>> getUserOrders(Long userId) {
        try {
            List<OrderDTO> orders = orderRepository.findByUserIdOrderByCreateTimeDesc(userId)
                    .stream()
                    .map(OrderDTO::new)
                    .collect(Collectors.toList());

            return new ApiResponse<>(true, "获取订单列表成功", orders);

        } catch (Exception e) {
            return new ApiResponse<>(false, "获取订单列表失败: " + e.getMessage());
        }
    }

    @Transactional
    public ApiResponse<OrderDTO> createOrder(Long userId, OrderCreateDTO createDTO) {
        System.out.println("OrderService - Creating order for userId: " + userId);
        System.out.println("OrderService - Package: " + createDTO.getPackageName() + ", Time: " + createDTO.getAppointTime());
        try {
            // 验证预约时间不能是过去的时间
            LocalDateTime appointTime = LocalDateTime.parse(createDTO.getAppointTime(), FORMATTER);
            if (appointTime.isBefore(LocalDateTime.now())) {
                return new ApiResponse<>(false, "预约时间不能是过去的时间");
            }

            // 创建订单
            Order order = new Order();
            order.setUserId(userId);
            order.setPackageName(createDTO.getPackageName());
            order.setPrice(createDTO.getPrice());
            order.setAppointTime(appointTime);
            order.setLocation(createDTO.getLocation());

            order = orderRepository.save(order);
            return new ApiResponse<>(true, "预约订单创建成功", new OrderDTO(order));

        } catch (Exception e) {
            throw new RuntimeException("创建订单失败: " + e.getMessage());
        }
    }

    @Transactional
    public ApiResponse<OrderDTO> updateOrderStatus(Long userId, Long orderId, OrderStatusDTO statusDTO) {
        try {
            // 验证订单是否存在且属于当前用户
            if (!orderRepository.existsByIdAndUserId(orderId, userId)) {
                return new ApiResponse<>(false, "订单不存在");
            }

            // 验证状态值
            Order.OrderStatus status;
            try {
                status = Order.OrderStatus.valueOf(statusDTO.getStatus());
            } catch (IllegalArgumentException e) {
                return new ApiResponse<>(false, "无效的状态值");
            }

            Order order = orderRepository.findById(orderId).get();
            order.setStatus(status);
            order = orderRepository.save(order);

            return new ApiResponse<>(true, "订单状态更新成功", new OrderDTO(order));

        } catch (Exception e) {
            throw new RuntimeException("更新订单状态失败: " + e.getMessage());
        }
    }

    @Transactional
    public ApiResponse<Void> deleteOrder(Long userId, Long orderId) {
        try {
            // 验证订单是否存在且属于当前用户
            if (!orderRepository.existsByIdAndUserId(orderId, userId)) {
                return new ApiResponse<>(false, "订单不存在");
            }

            orderRepository.deleteById(orderId);
            return new ApiResponse<>(true, "订单删除成功");

        } catch (Exception e) {
            throw new RuntimeException("删除订单失败: " + e.getMessage());
        }
    }
}
