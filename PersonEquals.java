package com.itheima.a04test;

public class PersonEquals {
    String name;
    int age;

    public PersonEquals(String name,int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return  true;
        if(o == null||getClass()!=o.getClass()) return  false;
        PersonEquals person = (PersonEquals) o;
        return age == person.age && name.equals(person.name);
    }

    public static void main(String[] args){
        PersonEquals p1 = new PersonEquals("小红",20);
        PersonEquals p2 = new PersonEquals("小红",20);
        System.out.println(p1.equals(p2));
    }
}
