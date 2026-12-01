package com.itheima.ui;

import com.itheima.domain.EnemyCharacter;
import com.itheima.domain.HeroCharacter;

import java.util.ArrayList;
import java.util.Scanner;

public class FightingGame {

    //启动游戏
    public void gameStart(String username){
        //1.显示游戏的标题
        System.out.println(username+"欢迎来到文字格斗游戏");

        //2.创建玩家角色（名字+属性分配）
        HeroCharacter player = createPlayerCharacter(username);

        //3.显示创建角色的信息和技能列表
        System.out.println("角色创建成功！");
        System.out.println("初始属性为：" + player.show());
        System.out.println("拥有的技能：" + player.showSkill());

        //4.创建多个敌人列表
        ArrayList<EnemyCharacter> enemyList = new ArrayList<>();
    enemyList.add(new EnemyCharacter("初级战士",80,15,10,"猛击"));
    enemyList.add(new EnemyCharacter("敏捷刺客",60,20,5,"快速攻击"));
    enemyList.add(new EnemyCharacter("重装坦克",120,10,20,"防御姿态"));
    enemyList.add(new EnemyCharacter("神秘法师",70,25,8,"火球术"));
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

            //剩余：20
            //   录入：10点
            //计算一下剩余还有多少个属性点
            points = points - input;

            //记录分配属性点
            values[i] = input;
        }

        //创建玩家角色的对象
        HeroCharacter player = new HeroCharacter(
                username,//角色名字
                100 + values[0]*10,//生命值
                10 + values[1]*2,//攻击力
                0 + values[2]*1//防御力
        );

        //添加玩家技能
        player.skillList.add("普通攻击");
        player.skillList.add("强力攻击");
        player.skillList.add("生命汲取");

        //把玩家的对象返回
        return  player;
    }
}
