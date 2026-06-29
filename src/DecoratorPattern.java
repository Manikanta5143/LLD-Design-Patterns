import java.util.zip.CheckedInputStream;

interface Coffee{
    public int cost();
    public String description();
}
class simplecoffe implements Coffee{
    @Override
    public int cost(){
        return 100;
    }
    @Override
    public String description(){
        return "simple coffee";
    }
}
class Milkdec implements Coffee{
    private  Coffee coffe;
    public Milkdec(Coffee coffe){
        this.coffe=coffe;
    }
    @Override
    public int cost(){
        return coffe.cost() + 20;
    }
    @Override
    public String description(){
        return coffe.description() + " added Milk";
    }
}
class ChocDecorator implements Coffee{
    private Coffee coffee;
    public ChocDecorator(Coffee coffee){
        this.coffee=coffee;
    }
    @Override
    public int cost(){
        return coffee.cost() + 50;
    }

    @Override
    public String description() {
        return coffee.description() + " added choco";
    }
}
interface Pizza{
    public int cost();
    public String description();
}
class Simplepizza implements Pizza{
    @Override
    public int cost(){
        return 100;
    }
    @Override
    public String description(){
        return "Simple pizza";
    }
}
class CheeseDec implements Pizza{
    private Pizza pizza;
    public CheeseDec(Pizza pizza){
        this.pizza=pizza;
    }
    @Override
    public int cost(){
        return pizza.cost() + 50;
    }
    public String description(){
        return pizza.description() + " added chesse";
    }
}

class ToppinsDec implements Pizza{
    private Pizza pizza;
    public ToppinsDec(Pizza pizza){
        this.pizza=pizza;
    }
    @Override
    public int cost(){
        return pizza.cost() + 100;

    }
    @Override
    public String description(){
        return pizza.description() + " added toppins";
    }
}

public class DecoratorPattern {
    public static void main(String[] args) {
        Coffee coffee=new simplecoffe();
        System.out.println(coffee.cost());
        coffee=new Milkdec(coffee);
        System.out.println(coffee.cost());
        coffee=new ChocDecorator(coffee);
        System.out.println(coffee.cost());

        //pizza
        Pizza pizza=new Simplepizza();
        System.out.println(pizza.cost());
        System.out.println(pizza.description());
        pizza=new CheeseDec(new CheeseDec(new ToppinsDec(pizza)));
        System.out.println(pizza.cost());
        System.out.println(pizza.description());
        pizza=new ToppinsDec(pizza);
        System.out.println(pizza.cost());
        System.out.println(pizza.description());
    }
}
