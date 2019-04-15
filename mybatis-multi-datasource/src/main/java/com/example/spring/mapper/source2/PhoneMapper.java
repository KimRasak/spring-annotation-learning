package com.example.spring.mapper.source2;

import com.example.spring.entity.Phone;
import com.example.spring.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface PhoneMapper {
    @Select("SELECT * FROM phone WHERE price = #{price}")
    Phone findByName(@Param("price") int price);


    @Insert("INSERT INTO phone(price) VALUES(#{price})")
    int insert(@Param("price") int price);
}
