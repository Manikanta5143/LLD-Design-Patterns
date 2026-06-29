interface Account{
    public void withdraw(int amount);
}
class RealAccount implements Account{
    @Override
    public void withdraw(int amount){
        System.out.println("Withdrew" + amount);
    }
}
class ATMProxy implements Account{
    private RealAccount account;
    private int pin;
    public ATMProxy(RealAccount account,int pin){
        this.account=account;
        this.pin=pin;
    }
    @Override
    public void withdraw(int amount){
        if(pin==1234){
            account.withdraw(amount);
        }else {
            System.out.println("Invalid");
        }
    }
}




public class Proxypattern {
    public static void main(String[] args) {
        Account account=new ATMProxy(new RealAccount(),1234);
        account.withdraw(10000);
        account=new ATMProxy(new RealAccount(),345);
        account.withdraw(8000);

    }
}
