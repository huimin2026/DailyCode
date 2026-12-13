package com.itheima.a01mathtest;

public class MathTest1 {
    public static void main(String[] args){
        //判断一个数是否为一个质数
        isPrime(997);
    }

    public static void isPrime(int number){
        for(int i = 2;i<=Math.sqrt(number);i++){
            System.out.println(i);
            if(number % i==0){
                System.out.println(number +"不是质数");
                return;
            }
        }
        System.out.println(number + "是质数");
    }
}
