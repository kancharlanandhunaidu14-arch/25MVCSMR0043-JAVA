package week6;

abstract class Rehan{
    abstract void engine();

}

class Venkat extends Rehan{

    @Override
    void engine() {
        System.out.println("i know how engine works");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        Rehan obj = new Venkat();
        obj.engine();
    }


}



/*
abstraction - 2types
abstract class
interface

hiding implementation,showing only external parts
NOTE:
if there is 2 abstract class or 1 interface
there should be atleast 1 class whixh implements it

--------------------------------------------------------------------------

 */

