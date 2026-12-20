package com.itheima.a05integertest;

public class IntegerTest2 {
    public static void main(String[] args){
        //1.把基本数据类型变成包装类
        Integer i = Integer.valueOf("200");
        System.out.println(i);

        //2.把包装类变回基本数据类型
        //  把对象里面的属性值给获取出来
        int num = i.intValue();
        System.out.println(num);

        //3.把字符串形式的整数变成int类型
        // 细节：
        //    如果字符串里面有非数字内容，但是会报错
        int num2 = Integer.parseInt("123");
        System.out.println(num2+111);

        //4.把十进制变成二进制
        String str1 = Integer.toBinaryString(10);
        System.out.println(str1);

        //5.把十进制变成八进制
        String str2 = Integer.toOctalString(100);
        System.out.println(str2);

        //6.把十进制变成十六进制
        String str3 = Integer.toHexString(999);
        System.out.println(str3);
    }
}
