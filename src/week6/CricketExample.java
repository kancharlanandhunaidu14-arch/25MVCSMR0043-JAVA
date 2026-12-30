package Week6;

abstract class VijayShankar{
    abstract void helicopterShot();
    void drive(){
        System.out.println("I know cover drive");
    }
}

class Dhoni extends VijayShankar{

    @Override
    void helicopterShot() {
        System.out.println("I know HELICOPTER SHOT");
    }
}

public class CricketExample {
    public static void main(String[] args) {
        VijayShankar obj = new Dhoni();
        obj.helicopterShot();
        obj.drive();
    }
}