import java.security.PublicKey;

interface Document1{
    public Document1 clone();
    public void show();
}
class DocClone implements Document1{
    private String name;
    private int pages;
    public DocClone(String name,int pages){
        this.pages=pages;
        this.name=name;
    }
    @Override
    public Document1 clone(){
        return new DocClone(name,pages);
    }
    public void show(){
        System.out.println(name + "with" + pages + " pages has been cloned");
    }
}

public class PrototypePattern {
    public static void main(String[] args) {
        Document1 document1=new DocClone("mani",100);
        Document1 d2= document1.clone();
        document1.show();
        d2.show();
    }
}
