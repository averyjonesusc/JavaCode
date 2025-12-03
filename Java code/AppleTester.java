import java.util.Scanner;
public class AppleTester {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		Apple a1 = new Apple();

		System.out.println("Enter type (Red Delicious, Golden Delicious, Gala, Granny Smith");
		String userType = key.nextLine();
		
		System.out.println("Enter apple weight (0-2 kg):");
		double userWeight = key.nextDouble();
		
		System.out.println("Enter apple price:");
		double userPrice = key.nextDouble();
		
		Apple a2 = new Apple(userType,userWeight,userPrice);
		
		
		System.out.println("\nApple #1");
		a1.writeOutput();
		
		System.out.println("\nApple #2");
		a2.writeOutput();
	}

}