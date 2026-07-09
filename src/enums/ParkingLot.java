package enums;

import java.util.*;

enum VehicleType {
    CAR,
    BIKE,
    TRUCK
}
abstract class Vehicle {

    private String vehicleNumber;
    private VehicleType vehicleType;

    public Vehicle(String vehicleNumber, VehicleType vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public String toString() {
        return vehicleType + " : " + vehicleNumber;
    }
}
class Car extends Vehicle{
    public Car(String vehiclenumber){
        super(vehiclenumber,VehicleType.CAR);
    }
}class Bike extends Vehicle{
    public Bike(String vehiclenumber){
        super(vehiclenumber,VehicleType.BIKE);
    }
}class Truck extends Vehicle{
    public Truck(String vehiclenumber){
        super(vehiclenumber,VehicleType.TRUCK);
    }
}
class ParkingSlot {
    private int slotNumber;
    private Vehicle vehicle;
    private boolean occupied;
    public ParkingSlot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.occupied = false;
    }
    public boolean isAvailable() {
        return !occupied;
    }
    public void parkVehicle(Vehicle vehicle) {
        if (!occupied) {
            this.vehicle = vehicle;
            occupied = true;
            System.out.println(vehicle + " parked at Slot " + slotNumber);
        } else {
            System.out.println("Slot already occupied.");
        }
    }
    public void removeVehicle() {
        if (occupied) {
            System.out.println(vehicle + " removed from Slot " + slotNumber);
            vehicle = null;
            occupied = false;
        }
    }
    public int getSlotNumber() {
        return slotNumber;
    }
    public Vehicle getVehicle() {
        return vehicle;
    }
}
class Floor {
    private int floorNumber;
    private List<ParkingSlot> parkingSlots;
    public Floor(int floorNumber, int numberOfSlots) {
        this.floorNumber = floorNumber;
        parkingSlots = new ArrayList<>();
        for(int i = 1; i <= numberOfSlots; i++){
            parkingSlots.add(
                    new ParkingSlot(i)
            );
        }
    }
    public ParkingSlot getAvailableSlot(){
        for(ParkingSlot slot : parkingSlots){
            if(slot.isAvailable()){
                return slot;
            }
        }
        return null;
    }
    public void parkVehicle(Vehicle vehicle){
        ParkingSlot slot = getAvailableSlot();
        if(slot != null){
            slot.parkVehicle(vehicle);
        }
        else{
            System.out.println("No Slot Available on Floor " + floorNumber);
        }
    }
}
public class ParkingLot {
      static void main() {
          Car car = new Car("AP39AB1234");

          Floor floor1 = new Floor(1, 3);

          floor1.parkVehicle(car);

    }
}



