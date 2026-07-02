package com.example.springboot.controller;

import com.example.springboot.common.Result;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

/**
 * @Author：高宇
 * @Description：平台状态控制器，0=打烊，1=营业
 * @Data Created in 2026-06-02 15:04
 * @Modified By:
 */
@RestController
@RequestMapping("/status")
public class StatusController {

    @Resource
    private RedisTemplate<String, String> redisTemplate;

    private static final String PLATFORM_STATUS_KEY = "platform:status";

    @GetMapping
    public Result getStatus() {
        String status = redisTemplate.opsForValue().get(PLATFORM_STATUS_KEY);
        if (status == null) {
            redisTemplate.opsForValue().set(PLATFORM_STATUS_KEY, "1");
            status = "1";
        }
        return Result.success(Integer.parseInt(status));
    }

    @PutMapping
    public Result updateStatus(@RequestParam Integer status, HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        if (!"admin".equals(role)) {
            return Result.error("403", "仅管理员可修改平台状态");
        }
        if (status != 0 && status != 1) {
            return Result.error("400", "状态值只能为0(打烊)或1(营业)");
        }
        redisTemplate.opsForValue().set(PLATFORM_STATUS_KEY, String.valueOf(status));
        return Result.success();
    }
}