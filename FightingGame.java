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

                //5.4 玩家回合：选择行动（1.普通攻击/2.强力一击/3.生命汲取）
                playerTurn(player,enemy);

                //5.5判断敌人是否被击败（判断敌方的血量是否为0）
                if(!enemy.isAlive()){
                    System.out.println("你击败了"+enemy.name+"!");
                    //我方胜利了，连胜计数器自增一次
                    wins++;
                    //循环结束，下方的代码就不需要再运行了
                    break;
                }
                //5.6 敌人回合：选择行动（50%的几率普通 攻击/50%的概率技能攻击/不同的敌人采取不同的技能进行攻击）
                enemyTurn(enemy,player);

                //5.7 判断玩家是否被击败
                if(!player.isAlive()){
                    System.out.println("你击败了"+enemy.name+"!");
                    break;//战斗停止
                }
                //如果没有被击败，则继续下一个回合
                round++;

            }
            //5.8 跟一个敌人的战斗结束之后，玩家胜利（继续战斗）玩家失败（游戏停止）
            if(player.isAlive()){
                //计算玩家要恢复多少点血（20-40）
                int healHP = r.nextInt(21) + 20;
                //恢复玩家的血量
                player.heal(healHP);
                //提示
                System.out.println("战斗结束！你恢复了"+healHP+"点生命值");
                System.out.println("当前胜场："+wins);
                System.out.println("===========================");
            }
            //5.9每胜利三场，人物的属性就需要增加
            if(player.isAlive()&&wins>0&&wins%3==0){
                System.out.println("恭喜！你获得了属性提升！");
                //提升最大生命值
                player.maxHP+=30;
                //提升攻击力
                player.attack+=5;
                //提升防御力
                player.defense+=3;
                //提示
                System.out.println("最大生命值+30，攻击力+5，防御力+3");
                System.out.println("当前属性："+player.show());
            }
            //5.10 询问玩家是否继续战斗
            if(player.isAlive()){
                System.out.println("继续下一次战斗？（y/n)");
                Scanner sc = new Scanner(System.in);
                String choose = sc.next();
                if("y".equalsIgnoreCase(choose)){
                    //战斗继续
                    count++;
                    //循环继续执行，开始和下一个敌人进行战斗
                    continue;
                } else if ("n".equalsIgnoreCase(choose)) {
                    //表示玩家不想继续玩了，跳出循环，整个游戏全部结束
                    break;
                }else{
                    System.out.println("没有这个选项，默认游戏继续");
                    continue;
                }

            }
        }
        //6.游戏的最终结算
        System.out.println("================");
    System.out.println("游戏结束！");
    System.out.println("总胜场："+wins);
    System.out.println("感谢游玩文字版格斗游戏");
    //停止虚拟机运行
        System.exit(0);
    }
    //敌人的回合
    private void enemyTurn(EnemyCharacter enemy, HeroCharacter player) {
        System.out.println("========"+enemy.name+"的回合=======");

        //计算当前是普通攻击50%
        //还是技能攻击50%---猛击 快速攻击 防御姿态 火球术
        //action:敌人要采取的攻击手段
        String action = "普通攻击";

        //进行概率的计算
        Random r = new Random();
        int num = r.nextInt(10);//0 1 2 3 4(普通攻击） 5 6 7 8 9（技能攻击）

        if(num >= 5){
            action = enemy.skill;
        }

        //根据不同的情况，采取不同的手段
        switch (action){
            case "普通攻击":
                System.out.println("敌人采取了普通攻击");
                //计算敌人用普通攻击给我造成了多少点伤害
                int damage1 = calculateDamage(enemy.attack,player.defense);
                //提示
                System.out.println(enemy.name+"对你使用了普通攻击，造成" + damage1 + "点伤害！");
                //我方扣血
                player.takeDamage(damage1);
                break;
            case "猛击":
                System.out.println("战士采取了猛击");
                int damage2 = calculateDamage((int)(enemy.attack*1.5),player.defense);
                System.out.println(enemy.name+"对你使用了猛击，造成" + damage2 + "点伤害！");
                player.takeDamage(damage2);
                break;
            case "快速攻击":
                System.out.println("刺客采取了快速攻击");
                int damage3=0;
                for (int i = 0; i < 2; i++) {
                    int temp = calculateDamage(enemy.attack/2,player.defense);
                    damage3 = damage3 + temp;
                }
                System.out.println(enemy.name+"对你使用了快速攻击，造成" + damage3 + "点伤害！");
                player.takeDamage(damage3);
                break;
            case "防御姿态":
                System.out.println("坦克采取了防御姿态");
                //修改变量
                enemy.defending = true;
                System.out.println(enemy.name+"摆出了防御姿态");
                break;
            case "火球术":
                System.out.println("法师采取了火球术");
                int damage4 =calculateDamage((int)(enemy.attack*1.8),player.defense);
                System.out.println(enemy.name+"对你使用了火球术，造成" + damage4 + "点伤害！");
                player.takeDamage(damage4);
                break;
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
    //玩家回合：选择行动（1.普通攻击/2.强力一击/3.生命汲取）
    public void playerTurn(HeroCharacter player,EnemyCharacter enemy){
        System.out.println("=====你的回合=====");
        System.out.println("1.普通攻击");
        System.out.println("2.强力一击");
        System.out.println("3.生命汲取");
        System.out.println("选择行动（1-3）：");
        Scanner sc = new Scanner(System.in);
        String choose = sc.next();
        switch(choose){
            default:
                System.out.println("没有这个操作，默认使用普通攻击");
            case "1":
                //我方的攻击力 - 对方的防御力 = 伤害
                int damage1 = calculateDamage(player.attack,enemy.defense);
                System.out.println("你对"+enemy.name+"使用普通攻击，造成"+damage1+"点伤害");
                //扣血的操作
                enemy.takeDamage(damage1);
                break;
            case "2":
                if(player.HP>10){
                    System.out.println("2.强力一击");
                    //消耗我方的技能给对方造成了多少点伤害
                    int damage2 = calculateDamage((int)(player.attack*1.8),enemy.defense);
                    //提示我给对方造成了多少点伤害
                    //消耗10HP，你对    使用了强力一击，造成31点伤害！
                    System.out.println("消耗10HP,你对"+enemy.name+"使用强力一击，造成"+damage2+"点伤害");
                    //给敌人进行扣血
                    enemy.takeDamage(damage2);
                }else{
                    System.out.println("体力不足，攻击失败~");
                }
                break;
            case "3":
                if(player.HP>10){
                    //消耗我方10HP
                    player.takeDamage(10);
                    //计算恢复的血量0-20
                    Random r = new Random();
                    int healHP = r.nextInt(21);
                    //真正的我方恢复血量
                    player.heal(healHP);
                    //提示：消耗10HP,你使用了生命汲取，恢复了10点生命值！
                    System.out.println("消耗10HP,你使用了生命汲取，恢复了"+healHP+"点生命值！");
                }else{
                    System.out.println("体力不足！恢复生命失败~");
                }
                break;
        }
    }

    //作用：用来计算双方战斗的时候，造成的伤害
    //普通攻击的调用方式：calculateDamage(我方攻击力，对方的防御力）；
    //技能攻击的调用方式：calculateDamage(我方攻击力*百分比，对方的防御力）；
    public int calculateDamage(int attack,int defense){
        //攻击力-防御力=造成的伤害
        int damage = attack - defense;
        if(damage < 1){
            damage = 1;
        }
        return  damage;
    }
}
