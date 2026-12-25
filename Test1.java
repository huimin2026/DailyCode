package com.itheima.a07bigdecimaltest;

import java.math.BigDecimal;

public class Test1 {
    public static void main(String[] args){
        //doble 直接计算，会有精度丢失
        double a = 0.1;
        double b = 0.2;
        System.out.println("double计算："+(a+b));

        //BigDecimal 精度计算，优先用字符串构造
        BigDecimal num1 = new BigDecimal("0.1");
        BigDecimal num2 = new BigDecimal("0.2");
        BigDecimal res = num1.add(num2);
        System.out.println("BigDecimal计算："+res);
    }
}
