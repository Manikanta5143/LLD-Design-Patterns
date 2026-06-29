import java.lang.management.MonitorInfo;
import java.util.Stack;

class Momento{
    private String text;
    public Momento(String text){
        this.text=text;
    }
    public String getText(){
        return text;
    }
}
class Texteditor{
    private String text;
    public void setText(String text){
        this.text=text;
    }
    public String getText(){
        return text;
    }
    public Momento save(){
        return new Momento(text);
    }
    public void restore(Momento momento){
        this.text= momento.getText();
    }
}
class History{
    private Stack<Momento>stack=new Stack<>();
    public void save(Momento momento){
        stack.push(momento);
    }
    public Momento undo(){
        if(stack.empty()) throw new IllegalArgumentException("empty");
        stack.pop();
        return stack.peek();
    }
}
class Momento1{
    private String level;
    public Momento1(String level){
        this.level=level;
    }
    public String getLevel(){
        return  level;
    }
}
class Game{
    private String level;
    public void setLevel(String level){
        this.level=level;
    }
    public String getLevel(){
        return level;
    }
    public Momento1 save(){
        return new Momento1(level);

    }
    public void restore(Momento1 momento){
        this.level = momento.getLevel();
    }
}
class GameHistory{
    private Stack<Momento1>stack=new Stack<>();
    public void save(Momento1 momento){
        stack.push(momento);
    }
    public Momento1 undo(){
        if(stack.size()<=1) throw new RuntimeException("stack empty");
        if(!stack.empty()) stack.pop();
        return stack.peek();
    }

}






















public class MomentoPattern {
    public static void main(String[] args) {
        Texteditor texteditor=new Texteditor();
        History history=new History();
        texteditor.setText("hello");
        history.save(texteditor.save());
        texteditor.setText("hello world");
        history.save(texteditor.save());
        System.out.println(texteditor.getText());


        Game game=new Game();
        GameHistory gameHistory=new GameHistory();
        game.setLevel("l1");
        gameHistory.save(game.save());
        System.out.println(game.getLevel());
        System.out.println(game.getLevel());
        game.setLevel("l2 reached");
        gameHistory.save(game.save());
        game.restore(gameHistory.undo());
        System.out.println(game.getLevel());











    }
}
