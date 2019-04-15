package com.example.spring.controller;

import com.example.spring.entity.Phone;
import com.example.spring.entity.User;
import com.example.spring.mapper.source1.UserMapper;
import com.example.spring.mapper.source2.PhoneMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MyController {
    @Autowired
    public UserMapper userMapper;

    @Autowired
    public PhoneMapper phoneMapper;

    @GetMapping("/user")
    public List<User> getUser() {
        return userMapper.findByName("a");
    }

    @PostMapping("/user/add")
    public int addUser() {
        return userMapper.insert("a");
    }

    @GetMapping("/phone")
    public List<Phone> getPhone() {
        return phoneMapper.findByPrice(10);
    }

    @PostMapping("/phone/add")
    public int addPhone() {
        return phoneMapper.insert(10);
    }
}
