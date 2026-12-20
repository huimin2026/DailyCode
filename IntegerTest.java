package com.itheima.a05integertest;

public class IntegerTest {public static void main(String[] args) {
    //1.构造方法
    //每一次都会在内存中创建一个新的Integer的对象
    Integer i1 = new Integer(100);
    Integer i2 = new Integer("100");
    System.out.println(i1 == i2);

    //2.静态方法
    Integer i3 = Integer.valueOf(127);
    Integer i4 = Integer.valueOf("127");
    System.out.println(i3 == i4);

    //直接赋值
    //就是第二种方式的简化写法
    Integer i5 = 128;
    Integer i6 = 128;
    System.out.println(i5 == i6);
}
}
