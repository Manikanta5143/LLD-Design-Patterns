
enum Direction{
    UP,
    DOWN,
    IDLE
}
class Request{

    private int sourceFloor;
    private int destinationFloor;

    public Request(int sourceFloor,int destinationFloor){

        this.sourceFloor=sourceFloor;
        this.destinationFloor=destinationFloor;

    }

    public int getSourceFloor(){
        return sourceFloor;
    }

    public int getDestinationFloor(){
        return destinationFloor;
    }

}
class Elevator{
    private int currentFloor;
    private Direction direction;
    public Elevator(){
        currentFloor=0;
        direction=Direction.IDLE;
    }
    public void processRequest(Request request){
        moveToSource(request.getSourceFloor());
        openDoor();
        closeDoor();
        moveToDestination(request.getDestinationFloor());
        openDoor();
        closeDoor();
        direction=Direction.IDLE;
    }
    private void moveToSource(int sourceFloor){
        if(currentFloor < sourceFloor)
            direction=Direction.UP;
        else if(currentFloor > sourceFloor)
            direction=Direction.DOWN;
        System.out.println("Moving from Floor "
                + currentFloor +
                " to Floor "
                + sourceFloor);
        currentFloor=sourceFloor;
    }
    private void moveToDestination(int destinationFloor){
        if(currentFloor < destinationFloor)
            direction=Direction.UP;
        else if(currentFloor > destinationFloor)
            direction=Direction.DOWN;
        System.out.println("Moving from Floor "
                + currentFloor +
                " to Floor "
                + destinationFloor);
        currentFloor=destinationFloor;
    }
    private void openDoor(){
        System.out.println("Door Opened");
    }
    private void closeDoor(){
        System.out.println("Door Closed");
    }
}
public class ElevatorDesign {
    static void main() {
        Elevator elevator=new Elevator();
        Request request=new Request(1,5);
        elevator.processRequest(request);
    }
}
