package week4;

import java.util.Arrays;

class GoogleAccount{
    int id;
    String pwd;
    public int getId() {
        return id;
    }


    public GoogleAccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }


    public void setPwd(String pwd) {
        this.pwd = pwd;
    }


}

public class GoogleEx {
    public static void main(String[] args) {
        GoogleAccount obj = new GoogleAccount(101, "1234");
        obj.setPwd("4321");
        System.out.println(obj.pwd);
    }

}
