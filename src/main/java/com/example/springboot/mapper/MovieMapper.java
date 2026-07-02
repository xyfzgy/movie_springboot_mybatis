package com.example.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springboot.entity.Movie;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author：高宇
 * @Description：
 * @Data Created in 2026-05-1412:11
 * @Modified By:
 */
@Mapper
public interface MovieMapper extends BaseMapper<Movie> {
    Movie selectOne(String name);
    void deleteByName(String name);
    void update(Movie movie);
    List<Movie> selectTop5ByCount();
    void updateCount(Integer id);
}
