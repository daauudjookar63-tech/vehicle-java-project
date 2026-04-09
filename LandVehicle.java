package assigment3;

public class LandVehicle extends Vehicle {
    protected int numWheels;

    public LandVehicle(String name, int maxPassengers, double maxSpeed, int numWheels) {
        super(name, maxPassengers, maxSpeed);
        this.numWheels = numWheels;
    }

    public void drive() {
        System.out.println(name + " is driving on land.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Wheels: " + numWheels);
    }
}