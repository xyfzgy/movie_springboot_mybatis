package com.example.springboot.service;

import com.example.springboot.entity.Customer;
import com.example.springboot.mapper.CustomerMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Resource
    private CustomerMapper customerMapper;

    public void addCustomer(Customer customer) {
        customerMapper.insert(customer);
    }

    public List<Customer> selectAll() {
        return customerMapper.selectList(null);
    }

    public Customer selectByName(String name) {
        return customerMapper.selectOne(name);
    }

    public Customer selectById(Integer id) {
        return customerMapper.selectById(id);
    }

    public void deleteCustomer(List<String> names) {
        for (String name : names) {
            customerMapper.deleteByName(name);
        }
    }

    public void deleteByName(String name) {
        customerMapper.deleteByName(name);
    }

    public void updateCustomer(Customer customer) {
        customerMapper.update(customer);
    }
}