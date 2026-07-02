package com.example.springboot.service;

import com.example.springboot.entity.Movie;
import com.example.springboot.entity.ScoreHistory;
import com.example.springboot.mapper.MovieMapper;
import com.example.springboot.mapper.ScoreHistoryMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ScoreHistoryService {
    @Resource
    private ScoreHistoryMapper scoreHistoryMapper;

    @Resource
    private MovieMapper movieMapper;

    public ScoreHistory get(Integer customerId, Integer movieId) {
        return scoreHistoryMapper.selectByCustomerAndMovie(customerId, movieId);
    }

    @Transactional
    public void addOrUpdate(ScoreHistory scoreHistory) {
        ScoreHistory existing = scoreHistoryMapper.selectByCustomerAndMovie(
                scoreHistory.getCustomerId(),
                scoreHistory.getMovieId()
        );

        if (existing != null && existing.getScore().equals(scoreHistory.getScore())) {
            return;
        }

        Movie movie = movieMapper.selectById(scoreHistory.getMovieId());
        if (movie == null) {
            throw new IllegalArgumentException("Movie not found");
        }

        if (existing == null) {
            scoreHistoryMapper.insert(scoreHistory);
            changeGradeCount(movie, scoreHistory.getScore(), 1);
        } else {
            scoreHistoryMapper.updateScore(
                    scoreHistory.getCustomerId(),
                    scoreHistory.getMovieId(),
                    scoreHistory.getScore()
            );
            changeGradeCount(movie, existing.getScore(), -1);
            changeGradeCount(movie, scoreHistory.getScore(), 1);
        }

        updateMovieScore(movie);
    }

    private void changeGradeCount(Movie movie, Integer score, int delta) {
        if (score == null) {
            return;
        }

        switch (score) {
            case 1 -> movie.setScoreGrade1(Math.max(0, safeCount(movie.getScoreGrade1()) + delta));
            case 2 -> movie.setScoreGrade2(Math.max(0, safeCount(movie.getScoreGrade2()) + delta));
            case 3 -> movie.setScoreGrade3(Math.max(0, safeCount(movie.getScoreGrade3()) + delta));
            case 4 -> movie.setScoreGrade4(Math.max(0, safeCount(movie.getScoreGrade4()) + delta));
            case 5 -> movie.setScoreGrade5(Math.max(0, safeCount(movie.getScoreGrade5()) + delta));
            default -> throw new IllegalArgumentException("Score must be between 1 and 5");
        }
    }

    private void updateMovieScore(Movie movie) {
        int g1 = safeCount(movie.getScoreGrade1());
        int g2 = safeCount(movie.getScoreGrade2());
        int g3 = safeCount(movie.getScoreGrade3());
        int g4 = safeCount(movie.getScoreGrade4());
        int g5 = safeCount(movie.getScoreGrade5());
        int total = g1 + g2 + g3 + g4 + g5;

        double score = total == 0 ? 0 : (1.0 * g1 + 2.0 * g2 + 3.0 * g3 + 4.0 * g4 + 5.0 * g5) / total;
        movie.setScore(Math.round(score * 10.0) / 10.0);
        movieMapper.update(movie);
    }

    private int safeCount(Integer count) {
        return count == null ? 0 : count;
    }
}
