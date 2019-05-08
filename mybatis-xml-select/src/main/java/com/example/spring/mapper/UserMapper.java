package com.example.spring.mapper;

import com.example.spring.entity.User;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

public interface UserMapper extends Mapper<User> {
    List<User> queryAllUser();
}

