package week1;
class Baby{
    String name;
    Baby(String name){

        this.name = name;
    }
}
public class constructorExample{
    public static void main(String[] arguments){
        Baby obj= new Baby("Nani");
        System.out.print(obj.name);

    }
}
