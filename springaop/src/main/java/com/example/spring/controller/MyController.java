package com.example.spring.controller;


import com.example.spring.annotation.ChangeValue;
import com.example.spring.annotation.PrintMessage;
import com.example.spring.entity.User;
import com.example.spring.service.UserServiceImpl;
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
    UserServiceImpl userServiceImpl;

    @GetMapping
    @Transactional
    public List<User> queryAllUser() {
       return userServiceImpl.queryAllUser("hello");
    }


    @ChangeValue
    @PrintMessage
    private String say(String str) {
        System.out.println(str);
        return str + "a";
    }

}
