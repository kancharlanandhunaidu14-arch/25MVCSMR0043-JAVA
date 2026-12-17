package week4;

class ammmamma{
    void chubby(){
        System.out.println("so cute");
    }
}

class amma extends ammmamma{

}

class son extends amma{
    void engineer(){
        System.out.println("i'm an engineer");
    }

}


public class familyEx {
    public static void main(String[] args) {
        son obj = new son();
        obj.chubby();
        obj.engineer();
        amma obj1 = new amma();
        obj1.chubby();

    }
}
