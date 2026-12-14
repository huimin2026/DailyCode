package com.itheima.a01mathtest;

public class Test {
        public static void main(String[] args) {
            // 1. Math 数学类
            System.out.println("Math：");
            System.out.println(Math.max(5,9)); // 最大值
            System.out.println(Math.random()); // 0~1随机小数

            // 2. System
            long time = System.currentTimeMillis();
            System.out.println("\n当前时间戳："+time);

            // 3. Object
            Person p = new Person("小花");
            System.out.println("\n"+p); // 调用toString

            // 4. 包装类
            Integer a = 66; // 装箱 int→Integer
            int b = a;     // 拆箱 Integer→int
            System.out.println("\n包装类：" + b);

            // 5. BigDecimal 解决小数不准
            java.math.BigDecimal num1 = new java.math.BigDecimal("0.1");
            java.math.BigDecimal num2 = new java.math.BigDecimal("0.2");
            System.out.println("\n精确相加：" + num1.add(num2));
        }
    }

    class Person{
        String name;
        public Person(String name){
            this.name = name;
        }
        // 重写toString，打印对象能看到内容
        @Override
        public String toString() {
            return "名字："+name;
        }
    }