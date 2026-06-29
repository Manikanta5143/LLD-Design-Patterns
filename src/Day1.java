class mobile{
    static String brand;
    int ram;
    static int rom;
    int battery;
    String processor;
    mobile(int bat,String nam){
        this.battery=bat;
        this.brand=nam;
        System.out.println("Object created");
    }

    void call(){
        System.out.println("call people");
        System.out.println(battery + " " + brand);
    }
    void switchon(){
        System.out.println("switch the tv on");
    }
    void switchoff(){
        System.out.println("phone is off");
    }


}
class bank {
    String name;
    int accountNo;
    int bal;

    bank(String nam,int acc,int bal){
        this.name=nam;
        this.accountNo=acc;
        this.bal=bal;
    }
    void balance() {
        System.out.println(bal);
    }
    void deposit(int amount){
        bal+=amount;
        System.out.println(bal);
    }
    void withdraw(int amount){
        if(bal>=amount){
            bal-=amount;
        }else{
            System.out.println("Insufficient balance");
        }
    }
    static int add(int am,int bal){
        return am+bal;
    }
}
class operation{

    static int sq(int n){
        return n*n;
    }
    static int fact(int n){
        int ans=1;
        for(int i=1;i<=n;i++){
            ans=ans*i;
        }
        return ans;
    }
}
public class Day1 {
    public static void main(String[] args) {
//        mobile m=new mobile(100,"mani");
//        mobile m1=new mobile(80,"sdv ekv ai");
//        m.call();
//        m1.call();
//        m.rom=100;
//        m1.rom=200;
//        m.ram=100;
//        m1.ram=200;
//        System.out.println(m1.ram);
//        m.call();
        System.out.println(operation.fact(5));
        System.out.println(operation.sq(5));
        System.out.println(bank.add(90,89));
//        bank b1=new bank("mani",89999,10000);
//        b1.balance();
//        b1.deposit(2000);
//        b1.withdraw(50000);
//        b1.balance();

    }
}
