package com.example.spring.controller;

import com.example.spring.RequestBody.AddBody;
import com.example.spring.RequestBody.AddPhoneBody;
import com.example.spring.entity.Phone;
import com.example.spring.entity.User;
import com.example.spring.mapper.source1.UserMapper;
import com.example.spring.mapper.source2.PhoneMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    public UserMapper userMapper;

    @Autowired
    public PhoneMapper phoneMapper;

    @GetMapping("/user")
    public User getUser() {
        return userMapper.findByName("a");
    }

    @PostMapping("/user/add")
    public int addUser(@RequestBody AddBody body) {
        return userMapper.insert(body.name);
    }

    @GetMapping("/phone")
    public Phone getPhone() {
        return phoneMapper.findByName(10);
    }

    @PostMapping("/phone/add")
    public int addPhone(@RequestBody AddPhoneBody body) {
        return phoneMapper.insert((body.price));
    }
}
