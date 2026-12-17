package week5;

class nanduDad{
    void laddu(){
        System.out.println("meghana dad won");
    }
}
class nandu extends nanduDad{
    void laddu(){
        System.out.println("meghana won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}
public class RuntimePolymorphismEx {
    public static void main(String[] args) {
//        nanduDad obj1 = new nanduDad();
       nandu obj2 = new nandu();
        nanduDad obj = new nandu();
        obj.laddu();
        obj2.jumka();



    }
}
/*
 nanduDad obj = new nandu();

reference       actualobject
 */