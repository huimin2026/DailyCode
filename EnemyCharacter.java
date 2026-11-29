package com.itheima.domain;

//表示敌人游戏人物的角色
public class EnemyCharacter extends Character{

    public String skill;
    public  boolean defending;//当前游戏人物是否拥有减少伤害的状态

    public EnemyCharacter(){
        super();
    }

    public EnemyCharacter(String name,int HP,int attack,int defense,String skill){
        super(name, HP, attack, defense);
        this.skill = skill;
    }

    //重写一下父类的方法
    @Override
    public void takeDamage(int damage){
        //如果处于防御状态，伤害减半
        //true：处于防御状态下 false：不处于防御状态
        if(defending){
            damage = damage / 2>1?damage/2:1;
            //表示防御状态只能持续一个回合
            defending = false;
        }
        //调用父类方法，扣除血量
        super.takeDamage(damage);
    }
}
