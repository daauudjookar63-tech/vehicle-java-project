package assigment3;

public class Jeep extends LandVehicle {

    public Jeep(String name, int maxPassengers, double maxSpeed, int numWheels) {
        super(name, maxPassengers, maxSpeed, numWheels);
    }

    public void soundHorn() {
        System.out.println(name + " is sounding the horn!");
    }
}