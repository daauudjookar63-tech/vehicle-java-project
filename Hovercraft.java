package assigment3;

public class Hovercraft extends Vehicle implements LandOperations, SeaOperations {

    public Hovercraft(String name, int maxPassengers, double maxSpeed) {
        super(name, maxPassengers, maxSpeed);
    }

    @Override
    public void enterLand() {
        System.out.println(name + " is entering land.");
    }

    @Override
    public void enterSea() {
        System.out.println(name + " is entering sea.");
    }
}