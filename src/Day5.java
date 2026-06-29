                                      //Singleton pattern
//Singleton ensures that a class has only one instance and provides a global access point to it.
class Database{

}
//Database d1 = new Database();
//Database d2 = new Database();
//Database d3 = new Database();
 // if three are instnaces are created then memeory waste and for some classes we need one object

//One Database Connection
//Shared by everyone
class Database2 {
    private static Database2 database = new Database2();

    public static Database2 getDatabase() {
        return database;
    }
}
//factory pattern;
interface Order{
    public void item();
}

class Pizza1 implements Order{
    public void item(){
        System.out.println("ordered pizza");
    }
}
class Burger implements Order{
    public void item(){
        System.out.println("ordered burger");
    }
}
class Restaurent{
    public static Order getOrder(String type){
        if(type.equalsIgnoreCase("pizza")){
            return new Pizza1();
        }
        if(type.equalsIgnoreCase("burger")){
            return new Burger();
        }
        throw new IllegalArgumentException("Invalid order");

    }
}
// strategy pattern
interface Sortstrategy{
    public void Sort(int[] a);
}
class Bubblesort implements Sortstrategy{
    public void Sort(int[] a){
        System.out.println("Bubble sort");
    }
}
class MergeSort implements Sortstrategy{
    public void Sort(int[] a){
        System.out.println("Merge sort");
    }

}
class Sortservice {
    Sortstrategy strategy;
    public Sortservice(Sortstrategy strategy){
        this.strategy=strategy;
    }
    public void Order(int[] a){
        strategy.Sort(a);
    }
}
public class Day5 {
    public static void main(String[] args) {
        Database2 d1=Database2.getDatabase();
        Database2 d2=Database2.getDatabase();
        System.out.println(d1==d2) ;
        // facotry
        Order o1=Restaurent.getOrder("pizza");
        Order o2=Restaurent.getOrder("burger");

        o1.item();
        o2.item();

        // stratergy'
        int[] arr={8,4,5,6,6};
        Sortstrategy m1=new MergeSort();
        Sortservice service =new Sortservice(m1);
        Sortstrategy b1=new Bubblesort();
        Sortservice s1=new Sortservice(b1);
        service.Order(arr);
        s1.Order(arr);


    }
}
