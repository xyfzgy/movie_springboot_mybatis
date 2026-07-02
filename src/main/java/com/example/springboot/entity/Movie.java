package com.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

/**
 * @Author：高宇
 * @Description：
 * @Data Created in 2026-05-1316:00
 * @Modified By:
 */
@TableName("movie")
public class Movie {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String type;
    private Date startTime;
    private Double price;
    private String img;
    private String introduction;
    private Integer hallId;
    private Integer count;
    private Double score;
    private Integer scoreGrade1;
    private Integer scoreGrade2;
    private Integer scoreGrade3;
    private Integer scoreGrade4;
    private Integer scoreGrade5;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public Integer getHallId() {
        return hallId;
    }

    public void setHallId(Integer hallId) {
        this.hallId = hallId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public Integer getScoreGrade1() {
        return scoreGrade1;
    }

    public void setScoreGrade1(Integer scoreGrade1) {
        this.scoreGrade1 = scoreGrade1;
    }

    public Integer getScoreGrade2() {
        return scoreGrade2;
    }

    public void setScoreGrade2(Integer scoreGrade2) {
        this.scoreGrade2 = scoreGrade2;
    }

    public Integer getScoreGrade3() {
        return scoreGrade3;
    }

    public void setScoreGrade3(Integer scoreGrade3) {
        this.scoreGrade3 = scoreGrade3;
    }

    public Integer getScoreGrade4() {
        return scoreGrade4;
    }

    public void setScoreGrade4(Integer scoreGrade4) {
        this.scoreGrade4 = scoreGrade4;
    }

    public Integer getScoreGrade5() {
        return scoreGrade5;
    }

    public void setScoreGrade5(Integer scoreGrade5) {
        this.scoreGrade5 = scoreGrade5;
    }
}
