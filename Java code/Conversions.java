import java.util.Scanner;

public class Conversions {
	
// Avery Jones	
	
	
	public static void showKilometers (double meters) 
	{
		double kilometers = meters *0.001;
		System.out.printf("%.2f meters = %.4f kilometers%n",meters,kilometers);
	}

	public static void showInches(double meters)
	{
		double inches = meters*39.37;
		System.out.printf("%.2f meters = %.2f inches%n ",meters,inches);
	}
	
	public static void showFeet(double meters) 
	{
		double feet = meters*3.281;
		System.out.printf("%.2f meters = %.2f feet%n ",meters,feet);
	}
	
}