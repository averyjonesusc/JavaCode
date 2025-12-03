public class CargoShip extends Ship{
	
	private double tonnage; // dead weight
	private double maxSpeed;
	
	// default constructor
	public CargoShip()
	{
		super();
		this.tonnage = 0.0;
		this.maxSpeed = 0.0;
		
	}
	
	public CargoShip (String xName, String xlaunchDate, double xtonnage, double xmaxSpeed)
	{
		super ();
		
		
	}
	
	public double getTonnage()
	{
		return tonnage;
	}

	public void setTonnage(double xTonnage)
	{
		if (xTonnage<0)
		{
			this.tonnage = 0.0;
		}
		else 
		{
			this.tonnage = xTonnage;
		}
	}
	public double getMaxSpeed()
	{
		return maxSpeed;
	}
	
	public void setMaxSpeed(double xmaxSpeed)
	{
		if(maxSpeed<0)
		{
			this.maxSpeed = 0.0;
		}
		else 
		{
		this.maxSpeed = xmaxSpeed;	
		}
	}
	
	public String writeOutput()
	
	{
		return "CargoShip Name:" +getName()+"Launch Date| "+getLaunchDate()+"|Tonnage (DWT): "+tonnage+" |Max Speed: "+maxSpeed;
	}
}