import java.util.HashMap;
import java.util.Map;
interface Tree{
    public void display(int x,int y);
}
class TreeType implements Tree{
    private String color;
    private String type;
    public TreeType(String color,String type){
        this.color=color;
        this.type=type;
    }
    @Override
    public void display(int x,int y) {
        System.out.println(color+"-" + type  + "tree");
    }
}
class TreeFactory{
    private static Map<String,Tree>map=new HashMap<>();
    public static Tree get(String color,String type) {
        String key = color + "-" + type;
        if (!map.containsKey(key)) {
            map.put(key, new TreeType(color, type));
        }
        return map.get(key);
    }
}

public class FlyweightPattern {
    public static void main(String[] args) {
        Tree t1=TreeFactory.get("green","oak");
        t1.display(10,20);
    }
}
