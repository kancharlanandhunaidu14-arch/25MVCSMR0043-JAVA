package week5;

class sherni{
    void eatingGame(){
        System.out.println("sheri won");

    }
}

class PuliBidda extends sherni{
    void eatingGame(){
        System.out.println("puibidda won");

    }
}
class pulchinaBida{
    void eatingGame(){
        System.out.println("chinna bidaa won");

    }
    void ludoGame(){
        System.out.println("puli chinnabidda ludo game won");
    }
}

public class TigerFamily {
    public static void main(String[] args) {
        sherni obj = new PuliBidda();
        pulchinaBida obj1 = new pulchinaBida();
        obj1.eatingGame();

    }
}
