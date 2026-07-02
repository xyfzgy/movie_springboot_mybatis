package com.example.springboot.controller;
import com.example.springboot.common.Result;
import com.example.springboot.entity.Admin;
import com.example.springboot.service.AdminService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.util.List;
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
@RequestMapping("/admin")
public class AdminController {
    @Resource
    private AdminService adminService;

    
    @PostMapping("/add")
    public Result addAdmin(@RequestBody Admin admin) {
        adminService.addAdmin(admin);
        return Result.success();
    }
    @GetMapping("/selectAll")
    public Result selectAll() {
        return Result.success(adminService.selectAll());
    }

    @GetMapping("/selectByName")
    public Result selectByName(@RequestParam String name) {
        Admin admin = adminService.selectByName(name);
        return Result.success(admin);
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Admin admin = adminService.selectById(id);
        return Result.success(admin);
    }

    @DeleteMapping("/delete")
    public Result deleteAdmin(@RequestBody List<String> names) {
        adminService.deleteAdmin(names);
        return Result.success();
    }

    @DeleteMapping("/deleteByName")
    public Result deleteByName(@RequestParam String name) {
        adminService.deleteByName(name);
        return Result.success();
    }

    @PutMapping("/update")
    public Result updateAdmin(@RequestBody Admin admin) {
        adminService.updateAdmin(admin);
        return Result.success();
    }
}
