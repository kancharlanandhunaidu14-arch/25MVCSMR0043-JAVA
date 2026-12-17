package week4;

import java.util.Arrays;

class mom{
    int money(){
        return 100111;
    }
    int height(){
        return 5;
    }

}
class sister extends mom{
    int money(){
        return 50000;

    }
    int height(){
        return 6;
    }

}

class brother extends mom{
    int money(){
        return 4000;

    }
    int height(){
        return 7;
    }
}

public class HierarEx {
    public static void main(String[] args) {
        mom obj = new mom();
        System.out.println(obj.money());
        System.out.println(obj.height());

        sister obj1 = new sister();
        System.out.println(obj1.money());
        System.out.println(obj.height());

        brother obj3 = new brother();
        System.out.println(obj3.money());
        System.out.println(obj3.height());


    }
}
