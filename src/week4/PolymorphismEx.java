package week4;

import java.util.Arrays;

class Mat{
    int add(int a,int b){
        return a + b;
    }
    int add(int a, int b, int c){
        return a + b +c;

    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat obj =new Mat();
        System.out.println(obj.add(10,20));
        System.out.println(obj.add(10,20,30));

    }
}
/*
polymorphism
compile time polymorphism (method overloading)
rountime polymorphism (method overriding)

compile time polymorphism (mmethod overloading )
-------------------------------------------------------

same class
method name should ne same
return type should be same
no of parameters should be different

---------------------------------------------
runtime polymorphisim (method overiding)
--------------------------------------------

multiple classes
method name should be same
return type should be same
noof parameters should be different

 */



