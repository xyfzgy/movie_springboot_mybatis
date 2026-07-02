package com.example.springboot.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.entity.Order;
import com.example.springboot.mapper.MovieMapper;
import com.example.springboot.mapper.OrderMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author：高宇
 * @Description：订单服务
 * @Data Created in 2026-05-17
 * @Modified By:
 */
@Service
public class OrderService {

    private final OrderMapper orderMapper;
    private final MovieMapper movieMapper;

    public OrderService(OrderMapper orderMapper, MovieMapper movieMapper) {
        this.orderMapper = orderMapper;
        this.movieMapper = movieMapper;
    }

    @Transactional
    public int buyMovie(Integer customerId, Integer movieId, String movieName, Double price, Integer quantity) {
        Order order = new Order(customerId, null, movieId, movieName, price * quantity);
        int result = orderMapper.insert(order);

        if (result > 0) {
            for (int i = 0; i < quantity; i++) {
                movieMapper.updateCount(movieId);
            }
        }

        return result;
    }

    @Transactional
    public int buyMovieByAdmin(Integer adminId, Integer movieId, String movieName, Double price, Integer quantity) {
        Order order = new Order(null, adminId, movieId, movieName, price * quantity);
        int result = orderMapper.insert(order);

        if (result > 0) {
            for (int i = 0; i < quantity; i++) {
                movieMapper.updateCount(movieId);
            }
        }

        return result;
    }

    public List<Order> getOrdersByCustomerId(Integer customerId) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getCustomerId, customerId).orderByDesc(Order::getOrderTime);
        return orderMapper.selectList(wrapper);
    }

    public Map<String, Object> getOrdersByCustomerIdPage(Integer customerId, int pageNum, int pageSize) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getCustomerId, customerId).orderByDesc(Order::getOrderTime);
        Page<Order> page = orderMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
        return toPageResult(page);
    }

    public List<Order> getOrdersByAdminId(Integer adminId) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getAdminId, adminId).orderByDesc(Order::getOrderTime);
        return orderMapper.selectList(wrapper);
    }

    public Map<String, Object> getOrdersByAdminIdPage(Integer adminId, int pageNum, int pageSize) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getAdminId, adminId).orderByDesc(Order::getOrderTime);
        Page<Order> page = orderMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
        return toPageResult(page);
    }

    public List<Order> getAllOrders() {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Order::getOrderTime);
        return orderMapper.selectList(wrapper);
    }

    public Map<String, Object> getAllOrdersPage(int pageNum, int pageSize) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Order::getOrderTime);
        Page<Order> page = orderMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
        return toPageResult(page);
    }

    private Map<String, Object> toPageResult(Page<Order> page) {
        Map<String, Object> result = new HashMap<>();
        result.put("list", page.getRecords());
        result.put("total", page.getTotal());
        result.put("pageNum", page.getCurrent());
        result.put("pageSize", page.getSize());
        result.put("pages", page.getPages());
        return result;
    }

    @Transactional
    public int deleteOrder(Integer orderId) {
        return orderMapper.deleteById(orderId);
    }
}