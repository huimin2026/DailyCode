package com.itheima.a04test;

public class ArrayCopyTest {
    public static void main(String[] args){
        int[] src = {1,2,3,4,5};
        int[] dest = new int[5];

        System.arraycopy(src,0,dest,0,3);

        for(int num : dest){
            System.out.println(num +"");
        }
    }
}
