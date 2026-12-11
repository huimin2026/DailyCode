package game;

import java.util.ArrayList;
import java.util.Scanner;

public class GameLogin {
    /*主程序人口类
    * 菜单：1.登录 2.注册 3.忘记密码*/

    public static void main(String[] args){
        //创建扫描器，接收控制台输入
        Scanner sc = new Scanner(System.in);
        //集合用来保存所有注册的用户对象
        ArrayList<User> userList = new ArrayList<>();

        //循环展示菜单，反复操作
        while(true){
            System.out.println("=====欢迎来到文字格斗游戏=====");
            System.out.println("请选择操作：1.登录 2.注册 3.忘记密码");
            //读取菜单选项
            int choice = sc.nextInt();
            //吸收换行符，防止nextLine读取空
            sc.nextLine();

            if(choice == 1){
                //登录功能：只需要用户名+密码
                System.out.println("请输入用户名：");
                String name = sc.nextLine();
                System.out.println("请输入密码");
                String pwd = sc.nextLine();

                boolean loginFlag = false;
                //遍历集合，核对账号密码
                for(User u : userList){
                    if(u.getUsername().equals(name)&&u.getPassword().equals(pwd)){
                        System.out.println("登录成功！");
                        loginFlag = true;
                        break;
                    }
                }
                if(!loginFlag){
                    System.out.println("用户名或者密码错误！");
                }

            }else if(choice == 2){
                //注册功能：用户名、密码、手机号
                System.out.println("请输入注册用户名");
                String name = sc.nextLine();
                System.out.println("请输入注册密码：");
                String pwd = sc.nextLine();
                System.out.println("请输入绑定手机号：");
                String phone = sc.nextLine();

                //调用工具类校验手机号
                if(!PhoneCheck.checkPhone(phone)){
                    System.out.println("手机号格式错误！必须是1开头，11位纯数字");
                    continue;
                }
                //创建用户对象存入集合
                User newUser = new User(name,pwd,phone);
                userList.add(newUser);
                System.out.println("注册成功");
            }else if(choice==3){
                //忘记密码流程
                System.out.println("请输入要找回密码的用户名：");
                String name = sc.nextLine();
                User findUser = null;

                //先查找这个用户名是否存在
                for(User u : userList){
                    if(u.getUsername().equals(name)){
                        findUser = u;
                        break;
                    }
                }
                if(findUser == null){
                    System.out.println("该用户名不存在！");
                    continue;
                }
                //用户名存在，校验绑定手机号
                System.out.println("请输入账号绑定的手机号：");
                String inputPhone = sc.nextLine();
                if(!findUser.getPhone().equals(inputPhone)){
                    System.out.println("手机号不匹配，重置失败");
                    continue;
                }
                //手机号一致，设置新密码
                System.out.println("请输入新密码：");
                String newPwd = sc.nextLine();
                findUser.setPassword(newPwd);
                System.out.println("密码重置成功");
            }
        }
    }
}
