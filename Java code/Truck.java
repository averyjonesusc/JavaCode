
public class Truck extends Vehicle{

	private double loadCapacity;
	private double towingCapacity;
	
	//defualt constructor
	public Truck()
	{
		super();
		this.loadCapacity = 0;
		this.towingCapacity = 0;
	}
	
	public Truck(String xmanufacturersName, int xNumOfCylinders, String xownersName, double xloadCapacity, double xtowingCapacity)
	
	{
		super(xmanufacturersName, xNumOfCylinders, xownersName);
		setLoadCapacity(xloadCapacity);
		setTowingCapacity(xtowingCapacity);
	}
	
	public double getLoadCapacity()
	{
		return this.loadCapacity;
	}
	
	public double getTowingCapacity()
	{
		return this.towingCapacity;
	}
	
	public void setLoadCapacity(double xloadCapacity)
	{
		if(xloadCapacity >= 0)
		{
			this.loadCapacity = xloadCapacity;
		}
		else 
		{
		System.out.println("Invalid value entered!");	
			
		}
	}
	public void setTowingCapacity(double xtowingCapacity)
	
	{
		if(xtowingCapacity>=0)
		{
			this.towingCapacity = xtowingCapacity;
		} 
		else 
		{
			System.out.println("Invalid value entered!");
			
		}
	}
	public boolean equals(Truck t)
	{
		return super.equals(t)&& t.getLoadCapacity()== this.loadCapacity
				&& t.getTowingCapacity() == this.towingCapacity;
	}
	
	public String toString() 
	{
		return super.toString() + " Load Capacity:" +this.loadCapacity+" tons"+" Towing Capacity:"+this.towingCapacity+" tons";
		
		
	}
	
}