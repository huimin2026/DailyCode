package com.itheima.domain;

import java.util.ArrayList;

//我方游戏人物角色
public class HeroCharacter extends Character{
    public ArrayList<String> skillList;

    //顺手把集合的对象也创建了
    //好处：外界我要给我方角色添加技能的时候，无需考虑集合，直接add就行了
    public HeroCharacter(){
        super();
        skillList = new ArrayList<>();
    }

    public HeroCharacter(String name,int HP,int attack,int defense){
        super(name, HP, attack, defense);
        skillList = new ArrayList<>();
    }
}
