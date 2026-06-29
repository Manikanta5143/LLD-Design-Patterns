import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

class vehicle{
    void start(){
        System.out.println("started");
    }
}
class car extends vehicle{
    void run(){
        System.out.println("run");
    }
    @Override
    void start(){
        System.out.println("car started");
    }
}

class bike extends vehicle{
    void go() {
        System.out.println("went");
    }
    void start(){
        System.out.println("bike started");
    }
}
// COMPOSITION
class Engine{
    void start1(){
        System.out.println("engine started");
    }
    void gone(){
        System.out.println("gone eddd");
    }
}
class plane{
    Engine eng=new Engine();
    void start1(){
        eng.start1();
        System.out.println("plane started");
    }
    void goe(){
        System.out.println("gone");
    }
}
//proj Library
class book{
    private int id;
    private String bookname;
    private String author;
    book(int id,String bookname,String author){
        this.id=id;
        this.author=author;
        this.bookname=bookname;
    }
    void show(){
        System.out.println(id + " " + bookname
         + " " + author);
    }
}
class Library{
     private List<book>books=new ArrayList<>();

     void addbook(book b){
         books.add(b);
     }
     void display(){

         for(book i: books){
             i.show();

         }
     }
}
public class Day3 {
    public static void main(String[] args) {
        vehicle c1;// only parent methods are allowed
        c1=new car();
        c1.start();
        c1=new bike();
        c1.start();
        // composiiton
        plane p=new plane();
        p.start1();
        p.goe();

        //proj
        book b1=new book(19,"ma","woma");
        book b2=new book(13,"m","wo");
        book b3=new book(12,"a","ma");
        Library l=new Library();
        l.addbook(b1);
        l.addbook(b3);
        l.addbook(b2);
        l.display();


    }
}
