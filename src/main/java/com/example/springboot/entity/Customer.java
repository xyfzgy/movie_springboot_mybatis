package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.TableName;

import java.util.List;

/**
 * @Author：高宇
 * @Description：
 * @Data Created in 2026-05-13 16:00
 * @Modified By:
 */
@TableName("customer")
public class Customer extends Admin{
    private String introduction;
    private int age;
    private List<Order> orders;

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}