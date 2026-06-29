import java.util.Random;

class CPU{
    public void start() {
        System.out.println("cpu started");
    }
}
class RAM{
    public void load(){
        System.out.println("Ram loaded");
    }
}
class HardDisk{
    public void read(){
        System.out.println("hardDisk read");
    }
}
class ComputerFacade{
    private CPU cpu;
    private RAM ram;
    private HardDisk hardDisk;
    public ComputerFacade(){
        cpu=new CPU();
        ram=new RAM();
        hardDisk=new HardDisk();
    }
    public void StartComp(){
        cpu.start();
        ram.load();
        hardDisk.read();
        System.out.println("Computer is started");
    }
}
class LaptopFacade{
    private CPU cpu;
    private  RAM ram;
    private HardDisk hardDisk;
    public LaptopFacade(){
        cpu=new CPU();
        ram=new RAM();
        hardDisk=new HardDisk();
    }
    public void StartLap(){
        cpu.start();
        ram.load();
        hardDisk.read();
        System.out.println("Laptop started");
    }

}
public class FacadePattern {
    public static void main(String[] args) {
        ComputerFacade  computer=new ComputerFacade();
        computer.StartComp();
        LaptopFacade laptop=new LaptopFacade();
        laptop.StartLap();
    }
}
