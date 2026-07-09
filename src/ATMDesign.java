class Bankaccount{
    private String accountnumber;
    private double balance;
    public Bankaccount(String accountnumber,double balance){
        this.accountnumber=accountnumber;
        this.balance=balance;
    }
    public double getBalance(){
        return balance;
    }
    public boolean withdraw(double amount){
        if(amount<=balance){
            balance-=amount;
            return true;
        }
        return false;
    }
}
class Card1{
    private int pin;
    private String cardNumber;
    private Bankaccount bankaccount;
    public Card1(int pin,String  cardNumber,Bankaccount bankaccount){
        this.bankaccount=bankaccount;
        this.cardNumber=cardNumber;
        this.pin=pin;
    }
    public boolean validatePin(int epin){
        return epin==pin;
    }
    public Bankaccount getBankaccount(){return  bankaccount;}
}
class ATM1 {
    public void authenticate(Card1 card, int enteredPin) {
        if (card.validatePin(enteredPin)) {
            System.out.println("PIN Verified");
        } else {
            System.out.println("Invalid PIN");
        }
    }
    public void showBalance(Card1 card) {
        System.out.println("Available Balance : ₹"
                + card.getBankaccount().getBalance());
    }
    public void withdraw(Card1 card, double amount) {
        if (card.getBankaccount().withdraw(amount)) {
            System.out.println("Please Collect Cash : ₹" + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}
public class ATMDesign {
    static void main() {
        Bankaccount account =
                new Bankaccount("ACC101",10000);

        Card1 card =
                new Card1(1234,"123455",account);

        ATM1 atm = new ATM1();
        atm.authenticate(card,1234);
        atm.showBalance(card);
        atm.withdraw(card,2000);
        atm.showBalance(card);
    }
}
