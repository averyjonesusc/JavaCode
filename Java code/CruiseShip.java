
public class CruiseShip extends Ship {

	private int passengerCapactiy;
	private int numCrew;
	
	public CruiseShip()
	{
		super();
		this.passengerCapactiy = 0;
		this.numCrew = 0;
	}
	//parameterized constructor
	public CruiseShip(String xName, String xlaunchDate, int xpassengerCapacity, int xnumCrew)
	{
		super();
		setName(xName);
		setLaunchDate(xlaunchDate);
		
		setpassengerCapacity(xpassengerCapacity);
		setnumCrew(xnumCrew);
		
	}
	
	public int getpassengerCapacity()
	{
		return passengerCapactiy;
			
	}
	
	public void setpassengerCapacity(int xpassengerCapacity)
	{
		if(xpassengerCapacity<0)
		{
			this.passengerCapactiy = 0;
		}
		else 
		{
		this.passengerCapactiy = xpassengerCapacity;	
		}
	}
	public int getnumCrew()
	{
		return numCrew;
	}
	public void setnumCrew( int xnumCrew)
	{
		if(numCrew<0)
		{
			this.numCrew = 0;
		}
		else 
		{
		this.numCrew = xnumCrew;	
		}
	}
	
	public String writeOutput()
	{
		return "CruiseShip Name:" +getName()+"|Launch Date:" +getLaunchDate()+"|Crew:"+numCrew+"|Passenger Capacity:"+passengerCapactiy;
				
	}
}