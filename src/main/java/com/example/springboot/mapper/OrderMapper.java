package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.Order;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Author：高宇
 * @Description：订单数据访问接口
 * @Data Created in 2026-05-17
 * @Modified By:
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

}