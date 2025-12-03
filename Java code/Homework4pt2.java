import java.util.Scanner;
public class Homework4pt2 {

	public static void main(String[] args) {

	Scanner key = new Scanner(System.in);
		
	double meters;
	int choice;
		
	System.out.print("Enter a distance in meters:");
	meters = key.nextDouble();
	
	if (meters<0) {
		System.out.println("Invalid value entered! ");
		System.exit(0);
	}
	System.out.println("\nSelect a conversion option:");
	System.out.println("1. Convert to kilometers");
	System.out.println("2. Convert to inches");
	System.out.println("3. Convert to feet");
	System.out.println("4. Quit");
	System.out.print("Enter your choce (1-4): ");
     choice = key.nextInt();
     
     // switch to call methods from converter
     
     switch (choice) 
     {
     case 1:
    	 Conversions.showKilometers(meters);
    	 break;
     case 2:
    	 Conversions.showInches(meters);
    	 break;
     case 3:
    	 Conversions.showFeet(meters);
    	 break;
     case 4:
    	 System.out.println("Goodbye!");
    	 break;
    	
    	default:
    		System.out.println("Invalid choice. Please enter 1-4");
    	 
    	 
     }
     
     
	}

}