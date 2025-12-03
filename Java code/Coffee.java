
public class Coffee {
	
	//instance variables
	private String coffeeName;
	private double caffeine;
	
	
	//default constructor
	public Coffee() 
	{
		this.coffeeName = "none";
		this.caffeine = 50;
	}
	//parameterized constructor
	public Coffee(String xcoffeeName, double xCaffeine) 
	{
		this.setcoffeeName(xcoffeeName);
		this.setcaffeine(xCaffeine);
	}
	
   //copy constructor 
	public Coffee (Coffee c) 
	{
		this.setcoffeeName(c.getcoffeeName());
		this.setcaffeine(c.getcaffenine());
	}
	
	//accessors
	public String getcoffeeName() 
	{
		return this.coffeeName;
	}
	
	public double getcaffenine()
	{
		return this.caffeine;
	}
	
	//mutators
	public void setcoffeeName(String xcoffeeName) 
	{
		if (xcoffeeName.equalsIgnoreCase("Cappuccino")
				||xcoffeeName.equalsIgnoreCase("Espresso")
				||xcoffeeName.equalsIgnoreCase("Mocha")
				||xcoffeeName.equalsIgnoreCase("Latte")
				||xcoffeeName.equalsIgnoreCase("Cold Brew")
				||xcoffeeName.equalsIgnoreCase("Iced Coffee")
				||xcoffeeName.equalsIgnoreCase("Black Coffee"))
		this.coffeeName = xcoffeeName;
		 
		else
		{
			System.out.println("Invalid coffee name entered");
		}
	} 
	
	

		
	
	
	public void setcaffeine(double xCaffeine) 
	{
		if (xCaffeine > 50 && xCaffeine <=300) {
			this.caffeine = xCaffeine;
		} 
		else 
		{
		System.out.println("Invalid caffeine content. Setting to default 50mg");	
		this.caffeine = 50;
		} 
		
		
	}
		
	public double riskyAmount() 
	{		
		return 180.0 / ((caffeine/100)*6.0);
	}
		
	public String toString() 
	{
		return "Coffee Name: "+coffeeName+ "\nCaffeine Content:"+caffeine+" mg";
	}
	
}