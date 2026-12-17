package week3;

import java.util.Arrays;

public class stringEx {
    public static void main(String[] args) {
        String s = new String("sai");
        String a = new String("sai");
        System.out.println(s==a);
        System.out.println(s.equals(a));
    }
}
/*
string is immutable, it creates new object
2 ways to create object

1) string literal
2)new keyword

== checks address reference
. equals to check the value
 */

