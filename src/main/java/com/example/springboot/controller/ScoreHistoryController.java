package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.entity.ScoreHistory;
import com.example.springboot.service.ScoreHistoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/scoreHistory")
public class ScoreHistoryController {
    @Resource
    private ScoreHistoryService scoreHistoryService;

    @GetMapping("/get")
    public Result get(@RequestParam Integer customerId, @RequestParam Integer movieId) {
        return Result.success(scoreHistoryService.get(customerId, movieId));
    }

    @PostMapping("/addOrUpdate")
    public Result addOrUpdate(@RequestBody ScoreHistory scoreHistory) {
        if (scoreHistory.getCustomerId() == null || scoreHistory.getMovieId() == null || scoreHistory.getScore() == null) {
            return Result.error("400", "customerId, movieId and score are required");
        }
        if (scoreHistory.getScore() < 1 || scoreHistory.getScore() > 5) {
            return Result.error("400", "score must be between 1 and 5");
        }

        scoreHistoryService.addOrUpdate(scoreHistory);
        return Result.success();
    }
}
