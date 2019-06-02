package com.example.spring.service;

import com.example.spring.annotation.ChangeValue;
import com.example.spring.entity.User;

import java.util.List;

public interface IService {

    public List<User> queryAllUser(String str);
}
