package com.example.spring.service;

import com.example.spring.entity.User;

import java.util.List;

public interface UserService {
    public List<User> queryAllUser(String str);
}
