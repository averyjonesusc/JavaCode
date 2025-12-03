import java.util.Scanner;
public class CoffeeTester {
//Avery Jones
	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		Coffee c1 = new Coffee();
		Coffee c2 = new Coffee();
		
		System.out.println("Welcome to the Coffee Tester Program!");
		
		//First coffee
		
		System.out.print("Enter the name of the first coffee:");
		String name1 = key.nextLine();
		
		System.out.print("Enter the caffenine content(50-300 mg): ");
		double caffeine1 = key.nextDouble();
		key.nextLine();
		
		c1.setcoffeeName(name1);
		c1.setcaffeine(caffeine1);
		
		System.out.print("\nEnter the name of the second coffee:");
		String name2 = key.nextLine();
		
		System.out.print("Enter the caffenine content (50-300 mg):");
		double caffeine2 = key.nextDouble();
		key.nextLine();		
		
		c2.setcoffeeName(name2);
		c2.setcaffeine(caffeine2);
		
		System.out.println("\nFirst Coffee: "+c1.getcoffeeName() + "("+c1.getcaffenine() + "mg)");
		System.out.println("Safe cups before risky:" +c1.riskyAmount());
		
		System.out.println("\nSecond Coffee: "+c2.getcoffeeName() + "("+c2.getcaffenine() + "mg) ");
		System.out.println("Safe cups before risky:" +c2.riskyAmount());
		
	}

}