package assigment3;

public class TestClas {

	    public static void main(String[] args) {

	        Jeep jeep = new Jeep("Wrangler", 5, 180, 4);
	        Frigate frigate = new Frigate("Warship", 120, 75, 5000);
	        Hovercraft hovercraft = new Hovercraft("HoverX", 20, 100);

	        System.out.println("=== Jeep ===");
	        jeep.displayInfo();
	        jeep.drive();
	        jeep.soundHorn();

	        System.out.println();

	        System.out.println("=== Frigate ===");
	        frigate.displayInfo();
	        frigate.launch();
	        frigate.fireGun();

	        System.out.println();

	        System.out.println("=== Hovercraft ===");
	        hovercraft.displayInfo();
	        hovercraft.enterLand();
	        hovercraft.enterSea();
	    }
	}