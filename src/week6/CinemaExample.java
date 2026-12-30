package week6;

abstract class EdhoCinema{
    abstract void avatarTechnology();
}

class avatar extends EdhoCinema{

    @Override
    void avatarTechnology() {
        System.out.println("I know Avatar");
    }
}
public class CinemaExample {
    public static void main(String[] args) {
        EdhoCinema obj = new avatar();
        obj.avatarTechnology();
    }
}
