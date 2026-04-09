package assigment3;

public class Frigate extends SeaVessel {

    public Frigate(String name, int maxPassengers, double maxSpeed, double displacement) {
        super(name, maxPassengers, maxSpeed, displacement);
    }

    public void fireGun() {
        System.out.println(name + " is firing its gun!");
    }
}