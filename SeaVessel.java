package assigment3;

public class SeaVessel extends Vehicle {
    protected double displacement;

    public SeaVessel(String name, int maxPassengers, double maxSpeed, double displacement) {
        super(name, maxPassengers, maxSpeed);
        this.displacement = displacement;
    }

    public void launch() {
        System.out.println(name + " is launching into the sea.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Displacement: " + displacement);
    }
}