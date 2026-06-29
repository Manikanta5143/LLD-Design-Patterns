
class Task implements Runnable{
    private Counter counter;
    public  Task(Counter counter){
        this.counter=counter;
    }
    @Override
    public void run (){
        for(int i=1;i<=1000;i++){
            counter.increment();
        }
    }

}
class Counter{
    int count=0;
    public  void increment(){
        count++;
    }
}

public class Threads {
    public static void main(String[] args) {
        Counter counter=new Counter();
        Runnable task=new Task(counter);
        Thread t1=new Thread(task,"thread 1");
        Thread t2=new Thread(task,"thread 2");
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(counter.count);
//        t1.start();



    }
}
