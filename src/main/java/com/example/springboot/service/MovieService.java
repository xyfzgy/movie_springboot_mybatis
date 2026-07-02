package com.example.springboot.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.entity.Movie;
import com.example.springboot.mapper.MovieMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author：高宇
 * @Description：
 * @Data Created in 2026-05-1412:09
 * @Modified By:
 */
@Service
public class MovieService {
    @Resource
    private MovieMapper movieMapper;

    private void calculateScore(Movie movie) {
        Integer g1 = movie.getScoreGrade1() != null ? movie.getScoreGrade1() : 0;
        Integer g2 = movie.getScoreGrade2() != null ? movie.getScoreGrade2() : 0;
        Integer g3 = movie.getScoreGrade3() != null ? movie.getScoreGrade3() : 0;
        Integer g4 = movie.getScoreGrade4() != null ? movie.getScoreGrade4() : 0;
        Integer g5 = movie.getScoreGrade5() != null ? movie.getScoreGrade5() : 0;

        int total = g1 + g2 + g3 + g4 + g5;
        if (total > 0) {
            double score = (1.0 * g1 + 2.0 * g2 + 3.0 * g3 + 4.0 * g4 + 5.0 * g5) / total;
            movie.setScore(Math.round(score * 10.0) / 10.0);
        }
    }

    public void addMovie(Movie movie) {
        calculateScore(movie);
        movieMapper.insert(movie);
    }

    public void updateMovie(Movie movie) {
        calculateScore(movie);
        movieMapper.update(movie);
    }

    public List<Movie> selectAll() {
        return movieMapper.selectList(null);
    }

    public Map<String, Object> selectAllPage(int pageNum, int pageSize) {
        Page<Movie> page = movieMapper.selectPage(new Page<>(pageNum, pageSize), null);
        return toPageResult(page);
    }

    public Movie selectByName(String name) {
        return movieMapper.selectOne(name);
    }

    public void deleteMovie(List<String> names) {
        for (String name : names) {
            movieMapper.deleteByName(name);
        }
    }

    public void deleteByName(String name) {
        movieMapper.deleteByName(name);
    }

    public List<Movie> selectTop5ByCount() {
        return movieMapper.selectTop5ByCount();
    }

    public List<Movie> getRanking() {
        LambdaQueryWrapper<Movie> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(Movie::getName, Movie::getType, Movie::getScore)
               .orderByDesc(Movie::getScore);
        return movieMapper.selectList(wrapper);
    }

    public Map<String, Object> getRankingPage(int pageNum, int pageSize) {
        LambdaQueryWrapper<Movie> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(Movie::getName, Movie::getType, Movie::getScore)
               .orderByDesc(Movie::getScore);
        Page<Movie> page = movieMapper.selectPage(new Page<>(pageNum, pageSize), wrapper);
        return toPageResult(page);
    }

    private Map<String, Object> toPageResult(Page<Movie> page) {
        Map<String, Object> result = new HashMap<>();
        result.put("list", page.getRecords());
        result.put("total", page.getTotal());
        result.put("pageNum", page.getCurrent());
        result.put("pageSize", page.getSize());
        result.put("pages", page.getPages());
        return result;
    }
}