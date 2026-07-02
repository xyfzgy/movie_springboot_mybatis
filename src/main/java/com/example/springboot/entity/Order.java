package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

/**
 * @Author：高宇
 * @Description：订单实体类
 * @Data Created in 2026-05-17
 * @Modified By:
 */
@TableName("`order`")
public class Order {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer customerId;
    private Integer adminId;
    private Integer movieId;
    private String movieName;
    private Double price;
    private Date orderTime;

    public Order() {
    }

    public Order(Integer customerId, Integer movieId, String movieName, Double price) {
        this.customerId = customerId;
        this.movieId = movieId;
        this.movieName = movieName;
        this.price = price;
        this.orderTime = new Date();
    }

    public Order(Integer customerId, Integer adminId, Integer movieId, String movieName, Double price) {
        this.customerId = customerId;
        this.adminId = adminId;
        this.movieId = movieId;
        this.movieName = movieName;
        this.price = price;
        this.orderTime = new Date();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public Integer getAdminId() {
        return adminId;
    }

    public void setAdminId(Integer adminId) {
        this.adminId = adminId;
    }

    public Integer getMovieId() {
        return movieId;
    }

    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Date getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(Date orderTime) {
        this.orderTime = orderTime;
    }
}