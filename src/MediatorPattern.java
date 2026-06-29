import java.util.ArrayList;
import java.util.List;
interface Mediator{
    public void send(Users user);
}
class Users{
    private String name;
    private Mediator mediator;
    public Users(String name,Mediator mediator){
        this.name=name;
        this.mediator=mediator;
    }
    public void sendmsg(){
        System.out.println(name + " sent message");
        mediator.send(this);
    }
    public void receivemsg(){
        System.out.println(name + " : received message");
    }
}
class Whatsapp implements Mediator{
    private Users user;
    List<Users>usersList=new ArrayList<>();
    public void addUser(Users user){
        usersList.add(user);
    }
    public void send(Users user){
        for(Users i : usersList){
            if(i!=user){

                i.receivemsg();
            }
        }
    }

}


public class MediatorPattern {
    public static void main(String[] args) {
        Whatsapp wtsp=new Whatsapp();
        Users u1=new Users("mani",wtsp);
        Users u2=new Users("sai",wtsp);
        Users u3=new Users("hemanth",wtsp);
        wtsp.addUser(u1);
        wtsp.addUser(u2);
        wtsp.addUser(u3);
        u1.sendmsg();



    }
}
