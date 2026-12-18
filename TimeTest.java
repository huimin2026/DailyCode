package com.itheima.a04test;

public class TimeTest {
    public static void main(String[] args){
        long start = System.currentTimeMillis();

        for(int i = 0;i<100000;i++){

        }

        long end = System.currentTimeMillis();
        System.out.println("耗时："+(end - start)+"ms");
    }
}
