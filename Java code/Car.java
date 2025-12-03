
public class Car extends Vehicle {

	private double gasMileage;
	private int NumOfPassengers;
	
	public Car()
	{
		super();
		this.gasMileage = 0.0;
		this.NumOfPassengers = 0;
	}
	
	public Car(String xmanufacturersName, int xNumOfCylinders, String xownersName, double xgasMileage, int xNumOfPassengers)
	{
		super(xmanufacturersName, xNumOfCylinders, xownersName);
		setGasMileage(xgasMileage);
		setNumOfPassengers(xNumOfPassengers);
	}
	
	public double getGasMileage()
	{
		return this.gasMileage;
	}
	
	public int getNumOfPassengers()
	{
		return this.NumOfPassengers;
	}
	
	public void setGasMileage(double xgasMileage)
	{
		if(xgasMileage >=0)
		{
			this.gasMileage = xgasMileage;
		}
		else
		{
			System.out.println("Invalid value entered! Must be greater than 0");
			this.gasMileage = 0.0;
		}
		
		
	}
	
	
	public void setNumOfPassengers(int xNumOfPassengers)
	{
		if(xNumOfPassengers >=0 )
		{
			this.NumOfPassengers = xNumOfPassengers;
		}
		else
		{
			System.out.println("Invalid value entered! Must be greater than 0");
			this.NumOfPassengers = 0;
		}
		
	}
	
	public boolean equals (Car c)
	{
		return super.equals(c) && c.getGasMileage() == this.gasMileage
				&& c.getNumOfPassengers() == this.getNumOfPassengers();
	}
	public String toString()
	{
		return "Gas Mileage "+this.gasMileage+ " Number of passengers: "+this.NumOfPassengers;
	}
	
}