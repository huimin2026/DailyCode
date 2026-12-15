package com.itheima.a02systemtest;

public class SystemTest {
    public static void main(String[] args){
        //1.currentTimeMillis获取当前时间毫秒值，统计耗时
        long start = System.currentTimeMillis();

        //2.arraycopy复制数组
        int[] src = {1,2,3,4};
        int[] dest = new int[4];
        System.arraycopy(src,0,dest,0,4);
        for (int i : dest) {
            System.out.println(i +"");
        }
        System.out.println();

        //3.getProperty获取系统属性
        String javaVer = System.getProperty("java.version");
        System.out.println("Java版本："+javaVer);

        long end = System.currentTimeMillis();
        System.out.println("运行耗时："+(end - start) + "ms");
    }
}
