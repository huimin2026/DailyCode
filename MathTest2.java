package com.itheima.a01mathtest;

import java.util.Scanner;

public class MathTest2 {
    public static void main(String[] args){
        /*自幂数：一个n位自然数等于自身各个数位上数字的n次幂之和。
举例：三位数 153：1^3+5^3+3^3=153；四位数 1634：1^4+6^4+3^4+4^4=1634。
键盘录入一个正整数，判断该数是否为自幂数。*/

        //1.键盘录入一个正整数
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个正整数：");
        int num = sc.nextInt();

        //定义一个第三方变量，保存原始数值，后面用来对比
        int temp = num;

        //2.把num看作一个字符串，字符串的长度就是数字的位数
        int len = (num +"").length();

        //3.获取到num上的每一位，计算每位数字的len次幂之和
        int sum = 0;
        while(num !=0){
            //获取到num最右边的数字
            int lastNumber = num%10;
            //去掉右边的数字
            num = num/10;
            //求lastNumber的N次幂，并进行累加
            sum += (int)Math.pow(lastNumber,len);
        }

        //判断：累加和 和 原来的数字temp比较
        if(sum==temp){
            System.out.println("自幂数");
        }else{
            System.out.println("非自幂数");
        }
        sc.close();
    }
}
