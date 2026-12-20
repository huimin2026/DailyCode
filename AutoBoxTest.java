package com.itheima.a05integertest;

public class AutoBoxTest {
    public static void main(String[] args){
        //自动装箱：基本类型 包装类
        Integer a = 100;
        //自动拆箱：包装类 基本类型
        int b = a;
        System.out.println("自动装箱：Integer a = 100 等价于 Integer a = Iteger.valueOf(100)");
        System.out.println("自动拆箱：int b = a 等价于 int b = a.itValue()");
        //练习1 对比==
        Integer i1 = 127;
        Integer i2 = 127;
        Integer i3 = 128;
        Integer i4 = 128;
        System.out.println(i1==i2);
        System.out.println(i3==i4);
        //练习2 包装类和基本类型比较（会自动拆箱）
        Integer i5 = 100;
        int i6 = 100;
        System.out.println(i5==i6);
    }
}
