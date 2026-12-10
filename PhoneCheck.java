package game;

public class PhoneCheck {
    /*手机校验工具类
    * 校验规则：1开头、一共11位、全部都是数字
    * 校验手机号格式是否合法
    * @parm phone 传入手机号字符串
    * @return 合法返回true,不合法返回false*/

    public static boolean checkPhone(String phone){
        //判断长度是不是11位
        if(phone.length()!=11){
            return  false;
        }
        //判断是不是以数字1开头
        if(!phone.startsWith("1")){
            return false;
        }
        //循环判断每一位是否都是数字
        for (int i = 0; i <phone.length() ; i++) {
            char c = phone.charAt(i);
            if(!Character.isDigit(c)){
                return false;
            }
        }
        //全部条件满足，手机号合法
        return  true;
    }

}
