package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.entity.Customer;
import com.example.springboot.service.CustomerService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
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
@RequestMapping("/customer")
public class CustomerController {
    @Resource
    private CustomerService customerService;


    @PostMapping("/add")
    public Result addCustomer(@RequestBody Customer customer) {
        try {
            customerService.addCustomer(customer);
            return Result.success();
        } catch (RuntimeException e) {
            return Result.error("400", e.getMessage());
        }
    }

    @GetMapping("/selectAll")
    public Result selectAll() {
        return Result.success(customerService.selectAll());
    }

    @GetMapping("/selectByName")
    public Result selectByName(@RequestParam String name) {
        Customer customer = customerService.selectByName(name);
        return Result.success(customer);
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Customer customer = customerService.selectById(id);
        return Result.success(customer);
    }

    @DeleteMapping("/delete")
    public Result deleteCustomer(@RequestBody List<String> names) {
        customerService.deleteCustomer(names);
        return Result.success();
    }

    @DeleteMapping("/deleteByName")
    public Result deleteByName(@RequestParam String name) {
        customerService.deleteByName(name);
        return Result.success();
    }

    @PutMapping("/update")
    public Result updateCustomer(@RequestBody Customer customer) {
        customerService.updateCustomer(customer);
        return Result.success();
    }
}
