package com.example.springboot.service;

import com.example.springboot.entity.Admin;
import com.example.springboot.mapper.AdminMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Resource
    private AdminMapper adminMapper;

    public void addAdmin(Admin admin) {
        adminMapper.insert(admin);
    }

    public List<Admin> selectAll() {
        return adminMapper.selectList(null);
    }

    public Admin selectByName(String name) {
        return adminMapper.selectOne(name);
    }

    public Admin selectById(Integer id) {
        return adminMapper.selectById(id);
    }

    public void deleteAdmin(List<String> names) {
        for (String name : names) {
            adminMapper.deleteByName(name);
        }
    }

    public void deleteByName(String name) {
        adminMapper.deleteByName(name);
    }

    public void updateAdmin(Admin admin) {
        adminMapper.update(admin);
    }
}