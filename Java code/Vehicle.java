
public class Vehicle {

	private String manufacturersName;
	private int NumOfCylinders;
	private String ownersName;
	
	//default constructor
	
	public Vehicle()
	{
		this.manufacturersName = "N/A";
		this.NumOfCylinders = 1;
		this.ownersName = "N/A";
	}
	
	//parameterized constructor
	
	public Vehicle(String xmanufacturersName, int xNumOfCylinders, String xownersName)
	{
		setManufactuersName(xmanufacturersName);
		setNumOfCylinders(xNumOfCylinders);
		setOwnersName(xownersName);
	}
	
	//accessor
	
	public String getManufacturersName()
	{
		return manufacturersName;
	}
	
	public void setManufactuersName(String xmanufacturersName)
	{
		this.manufacturersName = xmanufacturersName;
	}
	public int getNumOfCylinders()
	{
		return NumOfCylinders;
	}
	
	public void setNumOfCylinders(int xNumOfCylinders)
	{
		if(xNumOfCylinders > 0)
		{
			this.NumOfCylinders = xNumOfCylinders;
		}
		else 
		{
			System.out.println("Invalid value entered ");
		}
						
	}
	
	public String getOwnersName()
	{
		return ownersName;
	}
	public void setOwnersName(String xownersName)
	{
		this.ownersName = xownersName;
	}
	// methods
	public boolean equals(Vehicle v)
	{
		return super.equals(v) && v.getManufacturersName() == this.manufacturersName
				&& v.getNumOfCylinders() == this.NumOfCylinders
				&& v.getOwnersName() == this.ownersName;
	}
	public String toString()
	{
		return "Manufacturer:"+ this.getManufacturersName()+", Cylinders:"+this.NumOfCylinders+", Owner "+this.ownersName;
	}


}