import java.util.Scanner;

public class ShipNaviagtor {
//Avery Jones
	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		// first cruise ship
		System.out.println("Enter info for CruiseShip #1");
		
		CruiseShip cs1 = new CruiseShip();

		System.out.print("Enter name of the CruiseShip: ");
		cs1.setName(key.nextLine());
		
		System.out.print("Enter launch date(mm/dd/yyyy)");
		cs1.setLaunchDate(key.nextLine());
		
		System.out.print("Enter passenger capacity");
		cs1.setpassengerCapacity(key.nextInt());
		
		key.nextLine();
		
		System.out.print("Enter number of crew members");
		cs1.setnumCrew(key.nextInt());
	

		
		System.out.println();
		
		key.nextLine();
		// second cruise ship
		
		
		System.out.println("Enter info for CruiseShip #2");
		
		CruiseShip cs2 = new CruiseShip();
		
		System.out.print("Enter name of the CruiseShip: ");
		cs2.setName(key.nextLine());
		
		
		System.out.print("Enter launch date (mm/dd/yyyy)");
		cs2.setLaunchDate(key.nextLine());
		
		
		System.out.print("Enter passenger capacity");
		cs2.setpassengerCapacity(key.nextInt());
		
		key.nextLine();
		
		System.out.print("Enter number of crew members");
		cs2.setnumCrew(key.nextInt());
		
		
		
		System.out.println();
		key.nextLine();
		
		// cargo ship
		
		CargoShip cargo = new CargoShip();
		
		System.out.print("Enter name of the CargoShip: ");
		cargo.setName(key.nextLine());
		
		System.out.print("Enter launch date (mm/dd/yyyy)");
		cargo.setLaunchDate(key.nextLine());
		
		System.out.print("Enter tonnage(DWT):");
		cargo.setTonnage(key.nextDouble());
		
		key.nextLine();
		
		System.out.print("Enter max speed: ");
		cargo.setMaxSpeed(key.nextDouble());
		
		key.nextLine();
		
		System.out.println();
		
		// output
		
		
		System.out.println("Ship Information");
		System.out.println(cs1.writeOutput());
		System.out.println(cs2.writeOutput());
		System.out.println(cargo.writeOutput());
		
		
	}

}