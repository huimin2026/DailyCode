package com.itheima.a06bigintegertest;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class BigDemo {
    public static void main(String[] args){
        //BigInteger练习
        BigInteger a = BigInteger.valueOf(50);
        BigInteger b = new BigInteger("7");

        System.out.println("取模：" + a.mod(b));
        System.out.println("幂运算："+ a.pow(3));

        //BigDecimal除法、保留两位小数
        BigDecimal m = new BigDecimal("10");
        BigDecimal n = new BigDecimal("3");
        BigDecimal divideResult = m.divide(n,2, RoundingMode.HALF_UP);
        System.out.println("除法保留2位：" + divideResult);

        //比较大小
        BigDecimal x = new BigDecimal("2.50");
        BigDecimal y = new BigDecimal("2.5");
        System.out.println("比较结果："+x.compareTo(y));
    }
}
