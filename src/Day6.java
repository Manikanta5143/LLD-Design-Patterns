import javax.swing.*;
import javax.swing.plaf.ViewportUI;
import java.lang.reflect.GenericDeclaration;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.List;

interface Follower {
    public void update(String Reelname);
}
class User implements Follower{
    private String name;
    public User(String name) {
        this.name=name;
    }
    @Override
    public void update(String Reelname){
        System.out.println(name + " recieved notification for" + Reelname);
    }
}
class PremiumUser implements Follower{
    private String premiumname;
    public PremiumUser(String premiumname){
        this.premiumname=premiumname;
    }
    @Override
    public void update(String Reelname){
        System.out.println(premiumname + " recieved premium notification");
    }
}
class Instagrampage{
    private String pagename;
    private List<Follower>arr=new ArrayList<>();
    public Instagrampage(String pagename){
        this.pagename=pagename;
    }
    public void follow(Follower f){
        arr.add(f);
    }
    public void unfollow(Follower f){
        arr.remove(f);

    }
    public void notifyFoollowers(String Reelname){
        for(Follower i: arr){
            i.update(Reelname);
        }
    }
    public void upload(String Reelname){
        System.out.println("Reel has been uploaded");
        notifyFoollowers(Reelname);
    }
}

//builder pattern
class Moblie{
    private String brand;
    private int cost;
    private String storage;
    private String RAM;
    private Moblie(Builder builder) {
        this.brand=builder.brand;
        this.cost=builder.cost;
        this.storage=builder.storage;
        this.RAM=builder.RAM;
    }
    public void show(){
        System.out.println(brand + RAM + cost +storage);
    }
    public static class Builder{
        private String brand;
        private int cost;
        private String storage;
        private String RAM;
        Builder setBrand(String brand){
            this.brand=brand;
            return this;
        }Builder setCost(int cost){
            this.cost=cost;
            return this;
        }Builder setStorage(String storage){
            this.storage=storage;
            return this;
        }Builder setRAM(String RAM){
            this.RAM=RAM;
            return this;
        }
        public Moblie build(){

            return new Moblie(this);
        }
    }
}
class Car{
    private String name;
    private String engine;
    private String color;
    private boolean roof;
    private Car(Builder1 builder){
        this.name=builder.name;
        this.color=builder.color;
        this.engine=builder.engine;
        this.roof=builder.roof;
    }
    public void show1(){
        System.out.println(name+color+engine);
    }
    public  static  class Builder1{
        private String name;
        private String engine;
        private String color;
        private boolean roof;
        public Builder1 setColor(String color){
            this.color=color;
            return this;
        }
        public Builder1 setEngine(String engine){
            this.engine=engine;
            return this;
        }
        public Builder1 setName(String name){
            this.name=name;
            return this;
        }
        public Builder1 setRoof(boolean roof){
            this.roof=roof;
            return this;
        }
        public Car build(){
            if(name==null){
                throw new IllegalArgumentException("name is needed");
            }
            if(engine==null){
                throw new IllegalArgumentException("engine is needed");
            }
            return new Car(this);
        }
    }
}

//Adapter
interface TypeC{
    public void connectTypeC();
}
class OldCharger{
    public void connectUsb(){
        System.out.println("connected USB");
    }
}
class Adapter implements TypeC{
    private OldCharger charger;
    Adapter(OldCharger charger){
        this.charger=charger;
    }
    @Override
    public void connectTypeC(){
        System.out.println("connected to typec");
    }
}
interface Payment1{
    public void pay(double amount);
}
class Oldpayment{
    public void oldpay(){
        System.out.println("old payment");
    }
}
class Adapter1 implements Payment1{
    private Oldpayment payment;
    Adapter1(Oldpayment payment){
        this.payment=payment;
    }
    @Override
    public void pay(double amount){
        System.out.println("typec connected");
    }
}
public class Day6 {
    public static void main(String[] args) {
        Follower f1=new User("mani");
        Follower f2=new User("sai");
        Follower p1=new PremiumUser("Manikanta");
        Instagrampage striver=new Instagrampage("Striver");
        striver.follow(f1);
        striver.follow(f2);
        striver.follow(p1);
        String Reelname="System Design Reel";
        striver.upload(Reelname);
        // builder
        Moblie m1=new Moblie.Builder().setBrand("apple").setRAM("16gb").setCost(9000).setStorage("64 gb").build();
        m1.show();
        Car c1=new Car.Builder1().setColor("black").setEngine("v8").setName("bugatti").setRoof(true).build();
        c1.show1();
        //adapter
        OldCharger charger=new OldCharger();
        TypeC adapter=new Adapter(charger);
        adapter.connectTypeC();
        //adapter
        Oldpayment payment=new Oldpayment();
        Payment1 p=new Adapter1(payment);
        p.pay(10000);


    }
}
