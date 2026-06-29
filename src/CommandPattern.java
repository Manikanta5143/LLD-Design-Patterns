import javax.print.Doc;

interface Command{
    public void execute();
}
class Fan{
    public void on(){
        System.out.println("Fan on");
    }
}
class Tv{
    public void on(){
        System.out.println("TV on");
    }
}
class Remote{
    private Command command;
    public Remote(Command command){
        this.command=command;
    }
    public void pressButton(){
        command.execute();
    }
}
class Fancommand implements Command{
    private Fan fan;
    public Fancommand(Fan fan){
        this.fan=fan;
    }
    @Override
    public void execute(){
        fan.on();
    }
}
class Tvcommand implements Command{
    private Tv tv;
    public Tvcommand(Tv tv){
        this.tv=tv;
    }
    @Override
    public void execute(){
        tv.on();
    }
}

interface Command2{
    public void execute();
}
class Document{
    public void write(){
        System.out.println("write operation");
    }
    public void delete(){
        System.out.println("delete operation");
    }
}

class WriteCommand implements Command2{
    private Document document;
    public WriteCommand(Document document){
        this.document=document;
    }
    @Override
    public void execute(){
        document.write();
    }
}
class DeleteCommand implements Command2{
    private Document document;
    public  DeleteCommand (Document document){
        this.document=document;
    }
    @Override
    public void execute(){
        document.delete();
    }
}
class Editor{
    private Command2 command;
    public void setCommand(Command2 command) {
        this.command = command;
    }
    public void Operation(){
        command.execute();
    }
}
public class CommandPattern {
    public static void main(String[] args) {
//        Fan f1=new Fan();
//        Tv t=new Tv();
//        Remote remote=new Remote(new Fancommand(f1));
//        remote.pressButton();
//        remote=new Remote(new Tvcommand(t));
//        remote.pressButton();

        Document document=new Document();
        Editor editor=new Editor();
        editor.setCommand(new DeleteCommand(document));
        editor.Operation();



    }
}
