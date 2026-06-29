import java.util.ArrayList;
import java.util.List;

interface Filesystem{
    public void show();
}
class File implements Filesystem{
    private String name;
    public File(String name){
        this.name=name;
    }
    public void show(){
        System.out.println("File " + name);
    }
}
class Folder implements Filesystem{
    private String name;
    private List<Filesystem>files=new ArrayList<>();
    public Folder(String name){
        this.name=name;
    }
    public void add(Filesystem file){
        files.add(file);
    }
    public void show(){
        for(Filesystem file : files){
            file.show();
        }
    }
}
interface Mediacomponent{
    public void display();
}
class Video implements Mediacomponent{
    private String videoname;
    public Video(String videoname){
        this.videoname=videoname;
    }
    @Override
    public void display(){
        System.out.println("video is : " + videoname);
    }
}

class PlayList implements Mediacomponent{
    private String name;
    private List<Mediacomponent>videos=new ArrayList<>();
    public PlayList(String name){
        this.name=name;
    }
    public void add(Mediacomponent mediacomponent){
        videos.add(mediacomponent);
    }
    @Override
    public void display(){
        System.out.println("playlist name is : " + name);
        for (Mediacomponent mediacomponent:videos){
            mediacomponent.display();
        }
    }
}


















public class CompositePattern {
    public static void main(String[] args) {
        File file1=new File("mine");
        File file2=new File("your");
        File file3=new File("thre");
        Folder docs=new Folder("folder");
        docs.add(file1);
        docs.add(file2);
        docs.show();
        System.out.println();
        docs.add(file3);
        Folder root=new Folder("root");
        root.add(docs);
        root.show();




        Video v1=new Video("dsa");
        Video v2=new Video("lld");
        PlayList playList=new PlayList("topics");
        playList.add(v1);
        playList.add(v2);
        playList.display();
        Video v3=new Video("hld");
        PlayList placements=new PlayList("placements");
        placements.add(v3);
        placements.add(playList);
        placements.display();
    }
}

