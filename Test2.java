package com.itheima.a07bigdecimaltest;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Test2 {
    public static void main(String[] args){
        BigDecimal b1 = new BigDecimal("10.5");
        BigDecimal b2 = new BigDecimal("3.2");

        System.out.println("加法："+b1.add(b2));
        System.out.println("减法："+b1.subtract(b2));
        System.out.println("乘法："+b1.multiply(b2));
        //除法：保留2位，四舍五入
        System.out.println("除法："+b1.divide(b2, RoundingMode.HALF_DOWN));
    }
}
