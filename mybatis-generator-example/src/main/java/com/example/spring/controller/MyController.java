package com.example.spring.controller;


import com.example.spring.entity.User;
import com.example.spring.entity.UserExample;
import com.example.spring.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class MyController {
    @Autowired
    UserMapper userMapper;

    @GetMapping
    @Transactional
    public List<User> queryAllUser() { return userMapper.selectByExample(new UserExample()); }
}
