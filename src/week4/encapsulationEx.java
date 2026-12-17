package week4;

import java.util.Arrays;

class Student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}


public class encapsulationEx {
    public static void main(String[] args) {
        Student obj = new Student();
        obj.sname = "nandhu";
        obj.sid = 123;
        System.out.println(obj.sname);

    }

}





/*
Encapsulaton

binding data & methods together in an single entity
(to protect data through methods)

keep variables private ,
access variables through methods(which are public




 */