abstract class Handler{
    protected Handler next;
    public void setNext(Handler next){
        this.next=next;
    }
    abstract void handle(String level);
}
class Level1 extends Handler{
    public void handle(String level){
        if(level.equalsIgnoreCase("basic")){
            System.out.println("handle by 1");
        }
        else if(next!=null){
            next.handle(level);
        }
    }
}
class Level2 extends Handler{
    public void handle(String level){
        if(level.equalsIgnoreCase("medium")){
            System.out.println("Handled by 2");
        }else if(next!=null){
            next.handle(level);
        }
    }
}
class Manager extends Handler{
    public void handle(String level){
        if(level.equalsIgnoreCase("hard")){
            System.out.println("Handled by 3");
        }else if(next!=null){
            next.handle(level);
        }
    }
}
abstract class Filter{
    protected Filter next2;
    public void setNext2(Filter next2){
        this.next2=next2;
    }
    abstract void handle2(int cgpa,String skill,int projects);
}
class CGPAFilter extends Filter{
    public void handle2(int cgpa,String skill,int projects){
        if(cgpa<8){
            System.out.println("rejected cgpa");
        }else if(next2!=null){
            System.out.println("cleared cgpa");
            next2.handle2(cgpa,skill,projects);
        }
    }
}
class SkillFilter extends Filter{
    public void handle2(int cgpa,String skill,int projects){
        if(!skill.equalsIgnoreCase("java")){
            System.out.println("rejected skills");
        }else if(next2!=null){
            System.out.println("cleared skills");
            next2.handle2(cgpa,skill,projects);
        }
    }
}class ProjectFilter extends Filter{
    public void handle2(int cgpa,String skill,int projects){
        if(projects<3){
            System.out.println("rejected projects");
        }else if(next2!=null){
            System.out.println("cleared projects");
            next2.handle2(cgpa,skill,projects);
        }
    }
}
class HRShortlist extends Filter{
    public void handle2(int cgpa,String skill,int projects){
            System.out.println(" cleared HR round");

    }
}
public class ChainOfResponsibility {
    public static void main(String[] args) {
//        Handler handler1=new Level1();
//       Handler handler2=new Level2();
//       Handler manager =new Manager();
//        handler1.setNext(handler2);
//       handler2.setNext(manager);
//       handler1.handle("basic");
//       handler1.handle("medium");
//       handler1.handle("hard");

        Filter filter1=new CGPAFilter();
        Filter filter3=new ProjectFilter();
        Filter filter2=new SkillFilter();
        Filter HR=new HRShortlist();
        filter1.setNext2(filter2);
        filter2.setNext2(filter3);
        filter3.setNext2(HR);

        filter1.handle2(9,"java",4);
        System.out.println();
        filter1.handle2(6,"java",4);
        System.out.println();
        filter1.handle2(9,"python",4);
        System.out.println();
        filter1.handle2(9,"java",2);
    }
}
