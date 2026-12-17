package com.itheima.a03Objecttest;

public class ObjectTest {
    public static void main(String[] args) {
        Person p1 = new Person("小明", 19);
        Person p2 = new Person("小明", 19);

        System.out.println(p1);
        System.out.println(p1.equals(p2));
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age && name.equals(person.name);
    }
}
