import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class Task1 implements Runnable{
    private int id;
    public Task1(int id){
        this.id=id;
    }
    @Override
    public void run() {
        System.out.println("excuted task " + id + " by" + Thread.currentThread().getName());
    }
}
class Sumtask implements Callable<Integer>{
    @Override
    public Integer call(){
        return 10+30;
    }
}
public class ThreadPool {
    public static void main(String[] args) throws Exception {
        ExecutorService service= Executors.newFixedThreadPool(2);
//        for(int i=1;i<=5;i++){
//            service.submit(new Task1(i));
//        }
//        service.shutdown();
        Future<Integer>future=service.submit(new Sumtask());
        System.out.println(future.get());
        service.shutdown();
    }
}
