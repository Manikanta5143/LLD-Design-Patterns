import javax.swing.plaf.PanelUI;
//SOLID PRINCIPLES
//OCP
// payment system -
interface Payment{
    void pay();
}
class Upi implements Payment{
    public void pay(){
        System.out.println("paid upi");
    }
}
class Card implements Payment{
    public void pay(){
        System.out.println("Paid Card");
    }
}
class Netbanking implements Payment{
    public void pay(){
        System.out.println("paid using net banking");
    }
}

class Crypto implements Payment{
    public void pay(){
        System.out.println("Paid using Crypto");
    }
}
class Paymentservice{
    void processpayment(Payment payment){
        payment.pay();
    }
}
//LSP
//Don't force inheritance
//when the child cannot truly behave as the parent.
class Bird{
    void fly() {
        System.out.println("fly");
    }
}
class Sparrow extends Bird{
    void fly(){
        System.out.println("can fly");
    }
}
class Penguin extends Bird {
    void fly(){
        throw new RuntimeException("cannot fly");
    }
}
// here penguin cannot fly but sparrow can, this violates lsp so use interfaces

interface flyable{
    public void fly();
}
class Sparrow2 extends Bird implements flyable{
    public void fly(){
        System.out.println("can fly");
    }
}
class penguin2 extends Bird{
    // it does not implement flyable as it cannot fly
}

// ISP
//One Fat Interface to
//Many Small Interfaces
                                //Bad
interface Human{
     void work();
     void eat();
     void sleep();
}
abstract class Person implements Human{
    public void work(){
        System.out.println("can work");
    }

    @Override
    public void eat() {
    }

    @Override
    public void sleep() {
    }
}
abstract class Robot implements Human{
    // cannot implement eat,sleep so use interfaces
}
 interface Workable{
    public void work();
}
 interface Eatable{
    public void eat();
}
interface Sleepable{
    public void sleep();
}
//now person and robot implements whta they can do
class Person2 implements Workable,Eatable,Sleepable{
    public void work(){
    }
    public void eat(){}
    public void sleep(){}
}
class Robot2 implements Workable{
    public void work(){}
}


public class Day4 {
    public static void main(String[] args) {
        Payment p;
        p=new Card();
        p.pay();
        p=new Upi();
        p.pay();
        p=new Crypto();
        Paymentservice p1=new Paymentservice();
        p1.processpayment(p);
    }
}
