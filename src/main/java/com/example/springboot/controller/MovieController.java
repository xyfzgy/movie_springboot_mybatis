package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.entity.Movie;
import com.example.springboot.service.MovieService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
/**
 * @Author：高宇
 * @Description：
 * @Modified By:
 * get查询
 * Post新增
 * put修改
 * delete删除
 * 405出错是因为接口请求类型不匹配
 */

@RestController
@RequestMapping("/movie")
public class MovieController {
    @Resource
    private MovieService movieService;

    @PostMapping("/add")
    public Result addMovie(@RequestBody Movie movie) {
        movieService.addMovie(movie);
        return Result.success();
    }

    @GetMapping("/selectAll")
    public Result selectAll(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Map<String, Object> page = movieService.selectAllPage(pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/selectByName")
    public Result selectByName(@RequestParam String name) {
        Movie movie = movieService.selectByName(name);
        return Result.success(movie);
    }

    @DeleteMapping("/delete")
    public Result deleteMovie(@RequestBody List<String> names) {
        movieService.deleteMovie(names);
        return Result.success();
    }

    @DeleteMapping("/deleteByName")
    public Result deleteByName(@RequestParam String name) {
        movieService.deleteByName(name);
        return Result.success();
    }

    @PutMapping("/update")
    public Result updateMovie(@RequestBody Movie movie) {
        movieService.updateMovie(movie);
        return Result.success();
    }

    @GetMapping("/top5")
    public Result selectTop5ByCount() {
        return Result.success(movieService.selectTop5ByCount());
    }

    @GetMapping("/ranking")
    public Result getRanking(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Map<String, Object> page = movieService.getRankingPage(pageNum, pageSize);
        return Result.success(page);
    }
}
