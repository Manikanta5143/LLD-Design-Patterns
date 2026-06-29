import javax.swing.plaf.SpinnerUI;

interface Color{
    public void applyColor();
}
class Red implements Color{
    public void applyColor(){
        System.out.println("red color applied");
    }
}class Blue implements Color{
    public void applyColor(){
        System.out.println("blue color applied");
    }
}class Green implements Color{
    public void applyColor(){
        System.out.println("green color applied");
    }
}
abstract class Shape1 {
    protected Color color;
    public Shape1(Color color) {
        this.color=color;
    }
    abstract public void display();
}
class Circle1 extends Shape1{
    public Circle1(Color color){
        super(color);
    }
    public void display(){
        System.out.println("For circle");
        color.applyColor();
    }
}class Rectangle1 extends Shape1{
    public Rectangle1(Color color){
        super(color);
    }
    public void display(){
        System.out.println("For rectangle");
        color.applyColor();
    }
}class Square1 extends Shape1{
    public Square1(Color color){
        super(color);
    }
    public void display(){
        System.out.println("For sqaure");
        color.applyColor();
    }
}


public class BridgePattern {
    public static void main(String[] args) {
        Shape1 circle1= new Circle1(new Blue());
        Shape1 rectangle1= new Rectangle1(new Green());
        Shape1 square1= new Square1(new Red());
        circle1.display();
        square1.display();
        rectangle1.display();
    }
}
