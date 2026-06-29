class bank1{
    private String namee;
    private double balan;
    public String getNamee(){
        return namee;
    }
    public void setNamee(String name) {
        this.namee=name;
    }
    void gname (){
        System.out.println(namee);
    }

}
//pronj bank account with setters and getter
class bankacc{
    private String holder;
    private int accbal;
    void setHolder(String name){
        this.holder=name;
    }
    String getHolder(){
        return holder;
    }
    void setAccbal(int ami){
        this.accbal=ami;
    }
    int getAccbal(){
        return accbal;
    }
}
// abstarct
abstract class Shape{
    abstract void area();
}
class circle extends Shape{
    int a=5;

    public void area(){
        System.out.println(a*a);
    }
}
class rectangle extends Shape{
   int a;
   int b;
   rectangle(int a,int b){
       this.a=a;
       this.b=b;
   }
   void area(){
       System.out.println(a+b);
   }
}
// interface
interface not{
    void send();
}
class email implements not{
     public void send(){
        System.out.println("email");
    }
}
class sms implements not{
    public void send(){
        System.out.println("sms");
    }
}
class push implements not{
    public void  send(){
        System.out.println("pushed");
    }
}

public class Day2 {
    public static void main(String[] args) {
        bank1 b2=new bank1();
        System.out.println(b2.getNamee());
        b2.setNamee("mnai");
        System.out.println(b2.getNamee());
        // abstract

        Shape s1=new circle();
        Shape s2=new rectangle(2,8);
        s1.area();
        s2.area();
        // interface
        not n1=new email();
        not n2=new sms();
        not n3=new push();
        n1.send();
        n3.send();
        n2.send();
        //proj
        bankacc b4=new bankacc();
        b4.setAccbal(1000);
        System.out.println(b4.getAccbal());
        b4.setHolder("mani");
        System.out.println(b4.getHolder());



    }
}
