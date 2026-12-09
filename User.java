package game;

public class User {
    /*用户实体类
      封装用户信息：用户名、密码、手机号*/

    //用户名
    private String username;
    //密码
    private String password;
    //绑定手机号
    private String phone;

    /*构造方法，创建用户对象
    * @param username 用户名
    * @param password 密码
    * @param phone 手机号*/
    public User(){

    }

    public User(String username,String password,String phone){
        this.username = username;
        this.password = password;
        this.phone = phone;
    }

    //获取用户名
    public String getUsername(){
        return  username;
    }
    //获取密码
    public String getPassword(){
        return password;
    }
    //修改密码（忘记密码重置使用）
    public void setPassword(String password){
        this.password = password;
    }

    //获取手机号
    public String getPhone(){
        return  phone;
    }
}
