package com.itheima.a04test;

public class Cat {private String name;

    public Cat(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "小猫：" + name;
    }
}
