package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.ScoreHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ScoreHistoryMapper extends BaseMapper<ScoreHistory> {
    ScoreHistory selectByCustomerAndMovie(@Param("customerId") Integer customerId, @Param("movieId") Integer movieId);
    void updateScore(@Param("customerId") Integer customerId, @Param("movieId") Integer movieId, @Param("score") Integer score);
}
