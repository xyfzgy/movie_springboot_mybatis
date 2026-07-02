package com.example.springboot.exception;

import com.example.springboot.common.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @Author：高宇
 * @Description：
 * @Data Created in 2026-05-151:11
 * @Modified By:
 */
@ControllerAdvice("com.example.springboot.controller")
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result error(Exception e){
        e.printStackTrace();
        return Result.error();
    }
    @ExceptionHandler(CustomException.class)
    @ResponseBody//返回json串
    public Result error(CustomException e) {
        return Result.error(e.getCode(),e.getMsg());
    }
}
