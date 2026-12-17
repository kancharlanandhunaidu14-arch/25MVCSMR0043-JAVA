package week4;

import java.util.Arrays;

class Tiger{
    void eat(){
        System.out.println("simple eating");
    }
    void eat(String chicken) {
        System.out.println(chicken);
    }
    void eat(int bisleri){
        System.out.println(bisleri);

    }
}

public class AnimalEx {
    public static void main(String[] args) {
        Tiger obj =new Tiger();
        obj.eat();
        obj.eat("sneha chicken");
        obj.eat(15);

    }
}
