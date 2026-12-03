package com.itheima.ui;

import com.itheima.domain.EnemyCharacter;
import com.itheima.domain.HeroCharacter;

import java.util.ArrayList;
import java.util.Random;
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

         //5.准备战斗（依次跟多个敌人战斗）
         int count = 1;//记录当前我是跟第几个敌人进行战斗
         int wins = 0;//记录了胜利了几场

        //游戏中，我是依次跟多个敌人进行战斗，直到我方的生命值为0，游戏才会结束
        while(player.isAlive()){
            //进入循环，开始准备战斗

            //5.1 重置敌人的属性，敌人属性每场HP+10,ATK+3,DEF+2(敌人：越来越能打） （第二场的时候开始增加
            //第二场：意味着我第一场胜利了
            if(wins !=0){
                //获得到每一个敌人的信息，进行属性点的增加
                for (int i = 0; i < enemyList.size(); i++) {
                    EnemyCharacter c = enemyList.get(i);
                    //HP+10
                    c.maxHP = c.maxHP +10;
                    c.HP = c.maxHP;
                    //ATK+3
                    c.attack = c.attack +3;
                    //DEF+2
                    c.defense = c.defense+2;
                    //每场战斗之前，如果有减伤的buff,我们需要清空
                    c.defending = false;
                }
            }

            //5.2随机选择敌人（Random）
            Random r = new Random();
            int index = r.nextInt(enemyList.size());
            EnemyCharacter enemy = enemyList.get(index);
            System.out.println(enemy.show());

            //5.3 战斗开始
            System.out.println("------------------------");
            System.out.println("第"+count+"场战斗开始！对手："+enemy.name);

            //跟当前的敌人是第几回合
            int round = 1;
            while (player.isAlive()){
                //显示双方的状态（生命值）
                System.out.println("--------------------");
                System.out.println("第"+round +"回合开始！");
                //打印敌我双方的血条
                //方法
                System.out.println(getHealthBar(player.name,player.HP,player.maxHP));
                System.out.println(getHealthBar(enemy.name,enemy.HP,enemy.maxHP ));
            }
        }
    }
    //定义一个方法打印敌我双方的血条
    public String getHealthBar(String name,int HP,int maxHP){
        //满血状态下，打印20个方块
        int barLength = 20;
        //最大血量：200
        //当前血量：100
        int filled = (int)((HP*1.0/maxHP)*barLength);

        StringBuilder sb = new StringBuilder();
        sb.append(name).append(":[");

        //利用循环拼接方块和空格
        for (int i = 0; i < barLength; i++) {
            if(i<filled){
                sb.append("方块");
            }else{
                sb.append(" ");
            }
        }
        //] 100/100 HP
        sb.append("]").append(HP).append("/").append(maxHP).append("HP");

        return sb.toString();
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
