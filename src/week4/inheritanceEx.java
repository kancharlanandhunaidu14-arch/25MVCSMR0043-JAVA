package week4;

import java.util.Arrays;

class tharakDad{

    int height(){
        return 6;
    }

}

class tharak extends tharakDad{
    int height (){
        return 7;

    }
}

public class inheritanceEx {
    public static void main(String[] args) {
        tharak obj = new tharak();
        System.out.println(obj.height());


    }

}

/*
inheritance
aquiring properties and methods from class1 to anotherclass
total 5

single
multi level
hierarchial

 */