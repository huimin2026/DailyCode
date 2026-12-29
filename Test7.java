package itheima.demo;

public class Test7 {
    //定义一个学生类Student,有姓名name和年龄age，封装属性，提供get,set方法，重写toString。在main方法创建一个学生对象，赋值并打印学生信息
    public static void main(String[] args){
        Student7 s = new Student7();
        s.setAge(18);
        s.setName("小明");
        System.out.println(s);
    }
}
