package com.itheima.a06bigintegertest;

import java.math.BigDecimal;
import java.math.BigInteger;

public class BigTest {
    public static void main(String[] args){
        //1.BigInteger大整数计算
        BigInteger num1 = new BigInteger("1234567890123456789");
        BigInteger num2 = new BigInteger("9876543210987654321");

        System.out.println("加法：" +num1.add(num2));
        System.out.println("乘法："+num1.multiply(num2));

        //2.BigDecimal小数精确运输（解决浮点误差）
        BigDecimal d1 = new BigDecimal("0.1");
        BigDecimal d2 = new BigDecimal("0.2");
        System.out.println("小数相加："+d1.add(d2));
    }
}
