package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.service.OrderService;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * @Author：高宇
 * @Description：订单控制器
 * @Data Created in 2026-05-17
 * @Modified By:
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    @Resource
    private RedisTemplate<String, String> redisTemplate;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/buy")
    public Result buyMovie(@RequestBody Map<String, Object> requestBody) {
        String status = redisTemplate.opsForValue().get("platform:status");
        if ("0".equals(status)) {
            return Result.error("503", "平台已打烊，暂时无法购买");
        }

        Integer customerId;
        Integer movieId;
        Double price;
        Integer quantity;
        try {
            customerId = parseInteger(requestBody.get("customerId"));
            movieId = parseInteger(requestBody.get("movieId"));
            price = parseDouble(requestBody.get("price"));
            quantity = parseInteger(requestBody.get("quantity"));
        } catch (NumberFormatException e) {
            return Result.error("400", "订单参数格式错误");
        }

        String movieName = parseString(requestBody.get("movieName"));
        if (customerId == null || movieId == null || price == null || movieName == null || movieName.isEmpty()) {
            return Result.error("400", "订单参数不能为空");
        }

        if (quantity == null || quantity < 1 || quantity > 5) {
            return Result.error("400", "购票数量必须为1-5张");
        }

        try {
            int result = orderService.buyMovie(customerId, movieId, movieName, price, quantity);
            if (result > 0) {
                return Result.success("购买成功");
            } else {
                return Result.error("500", "购买失败");
            }
        } catch (Exception e) {
            System.err.println("购票异常: " + e.getMessage());
            return Result.error("500", "购票失败: " + e.getMessage());
        }
    }

    @PostMapping("/buy/admin")
    public Result buyMovieByAdmin(@RequestBody Map<String, Object> requestBody) {
        String status = redisTemplate.opsForValue().get("platform:status");
        if ("0".equals(status)) {
            return Result.error("503", "平台已打烊，暂时无法购买");
        }

        Integer adminId;
        Integer movieId;
        Double price;
        Integer quantity;
        try {
            adminId = parseInteger(requestBody.get("adminId"));
            movieId = parseInteger(requestBody.get("movieId"));
            price = parseDouble(requestBody.get("price"));
            quantity = parseInteger(requestBody.get("quantity"));
        } catch (NumberFormatException e) {
            return Result.error("400", "订单参数格式错误");
        }

        String movieName = parseString(requestBody.get("movieName"));
        if (adminId == null || movieId == null || price == null || movieName == null || movieName.isEmpty()) {
            return Result.error("400", "订单参数不能为空");
        }

        if (quantity == null || quantity < 1 || quantity > 5) {
            return Result.error("400", "购票数量必须为1-5张");
        }

        try {
            int result = orderService.buyMovieByAdmin(adminId, movieId, movieName, price, quantity);
            if (result > 0) {
                return Result.success("购买成功");
            } else {
                return Result.error("500", "购买失败");
            }
        } catch (Exception e) {
            System.err.println("管理员购票异常: " + e.getMessage());
            return Result.error("500", "购票失败: " + e.getMessage());
        }
    }

    @GetMapping("/customer/{customerId}")
    public Result getOrdersByCustomerId(
            @PathVariable Integer customerId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Map<String, Object> page = orderService.getOrdersByCustomerIdPage(customerId, pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/admin/{adminId}")
    public Result getOrdersByAdminId(
            @PathVariable Integer adminId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Map<String, Object> page = orderService.getOrdersByAdminIdPage(adminId, pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/all")
    public Result getAllOrders(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Map<String, Object> page = orderService.getAllOrdersPage(pageNum, pageSize);
        return Result.success(page);
    }

    @DeleteMapping("/{orderId}")
    public Result deleteOrder(@PathVariable Integer orderId) {
        try {
            int result = orderService.deleteOrder(orderId);
            if (result > 0) {
                return Result.success("删除成功");
            } else {
                return Result.error("500", "删除失败");
            }
        } catch (Exception e) {
            return Result.error("500", "删除异常: " + e.getMessage());
        }
    }

    private String parseString(Object obj) {
        return obj == null ? null : obj.toString();
    }

    private Integer parseInteger(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            String value = ((String) obj).trim();
            return value.isEmpty() ? null : Integer.parseInt(value);
        }
        return null;
    }

    private Double parseDouble(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof String) {
            String value = ((String) obj).trim();
            return value.isEmpty() ? null : Double.parseDouble(value);
        }
        return null;
    }
}
