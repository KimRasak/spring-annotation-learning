package com.example.spring;

import com.example.spring.A;

public class B extends A {
    public static int b = 3;

    static {
        System.out.println("loading com.example.spring.B");
    }
}
