
public class Apple {
//Avery Jones
	private String type;
	private double weight;
	private double price;
	
	//default constructor
	public Apple()
	{
		this.type = "Gala";
		this.weight = 0.5;
		this.price = 0.88;
	}
	//parameterized constructor
	public Apple (String xType, double xWeight, double xPrice)
	{
		this.setType(xType);
		this.setWeight(xWeight);
		this.setPrice(xPrice);
	}
	
	// copy constructor
	public Apple(Apple a)
	{
	this.setType(a.getType());
	this.setWeight(a.getWeight());
	this.setPrice(a.getPrice());
	}
	
	//accessors
	public String getType() 
	{
		return this.type;
	}
	public double getWeight()
	{
		return this.weight;
	}
	
	public double getPrice() 
	{
		return this.price;
	}
	
	// mutators
	
	public void setType(String xType) 
	{
		if (xType.equalsIgnoreCase("Red Delicious")
				||xType.equalsIgnoreCase("Golden Delicious")
				||xType.equalsIgnoreCase("Gala")
				||xType.equalsIgnoreCase("Granny Smith")) 
		{
			this.type = xType;	
		}
		else 
		{
			System.out.println("Invalid type. Defaulting to Gala.");
			this.type = "Gala";
		}
			    
		
			
		
		
	}
	
	public void setWeight(double xWeight)
	{
		if(xWeight > 0 && xWeight <= 2) 
		{
			this.weight = xWeight;
		}
		else 
		{
			System.out.println("Invalid weight entered. Defaulting to 0.5");
			this.weight = 0.5;
		}
	}
	
	public void setPrice(double xPrice)
	{
		if (xPrice>=0) 
		{
		this.price = xPrice;	
		}
		else 
		{
		System.out.println("Invalid value for price entered!");	
		this.price = 0.88;
		}
		
	}
	
	public void writeOutput()
	{
		System.out.println("Apple type: "+type);
		System.out.println("Apple weight: "+weight+ "kg");
		System.out.println("Apple price: $" +price);
	}
	
	
	
	
}