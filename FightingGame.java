package com.itheima.ui;

import com.itheima.domain.HeroCharacter;

import java.util.Scanner;

public class FightingGame {

    //启动游戏
    public void gameStart(String username){
        //1.显示游戏的标题
        System.out.println(username+"欢迎来到文字格斗游戏");
    }

    //作用：用来创建一个玩家的角色
    //参数：用户名
    //返回值（结果）：创建好的玩家角色

    public HeroCharacter createPlayerCharacter(String username) {
        System.out.println("创建您的角色：");
        System.out.println("您的角色名为：" + username);

        //属性分配
        int points = 20;

        //提示：
        System.out.println("请分配属性点（共20点）：");
        System.out.println("1.生命值（每点+10HP）");
        System.out.println("2.攻击力（每点+2ATK）");
        System.out.println("3.防御力（每点+1DEF）");

        Scanner sc = new Scanner(System.in);

        //定义数组把要提示的语句存起来
        String[] attributes = {"生命值","攻击力","防御力"};
        //定义数组记录三个属性分配的属性点
        int[] values = new int[3];

        //利用一个循环分配属性点
        for(int i = 0;i<attributes.length;i++){
            System.out.println("分配点数到"+attributes[i] + "(剩余点数：" + points+")");
            //input表示当前用户键盘录入的数据（要分配的属性点）
            int input = sc.nextInt();

            //如果要分配的属性点为负数
            if(input < 0){
                System.out.println("无效输入！默认分配0点");
                input = 0;
            }

            //如果分配点超出剩余点数
            if(input > points){
                System.out.println("属性点不足！剩余属性点全部分配到：" + attributes[i]);
                input = points;
            }

        }
    }
}
