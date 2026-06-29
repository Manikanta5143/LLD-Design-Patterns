interface State{
    public void execute();

}
class RedSignal implements State{
    public void execute(){
        System.out.println("red signal");
    }
}class yellowSignal implements State{
    public void execute(){
        System.out.println(" yellow signal");
    }
}class GreenSignal implements State{
    public void execute(){
        System.out.println("green signal");
    }
}
class TrafficLight {
    private State state;

    public void setLight(State state) {
        this.state = state;
    }
    public void display() {
        state.execute();
    }
}
interface State2{
    public void showState();
}
class NoCardState implements State2{
    public void showState(){
        System.out.println("No card ");
    }
}
class CardInsertedState implements State2{
    public void showState(){
        System.out.println("Card Inserted");
    }
}class PinVerifiedState implements State2{
    public void showState(){
        System.out.println("Pin verified");
    }
}
class ATM{
    private State2 state;
    public void setState(State2 state){
        this.state=state;
    }
    public void ShowState(){
        state.showState();
    }
}


public class StatePattern {
    public static void main(String[] args) {
        State state=new GreenSignal();
        TrafficLight light=new TrafficLight();
        light.setLight(state);
        light.display();

        ATM atm=new ATM();
        atm.setState(new CardInsertedState());
        atm.ShowState();
        atm.setState(new NoCardState());
        atm.ShowState();
        atm.setState(new PinVerifiedState());
        atm.ShowState();
    }
}
