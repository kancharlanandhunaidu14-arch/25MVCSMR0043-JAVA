package week1;
class Bank{
    int amount;

    void deposit(int a){
        this.amount = a;

    }
    void checkbalance() {
        System.out.println(amount);
    }
}
public class BankExample{
    public static void main(String[] args){
        Bank obj = new Bank();
        obj.deposit(1000);
        obj.checkbalance();
    }
}