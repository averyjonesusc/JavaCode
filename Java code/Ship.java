//Avery Jones
public class Ship {

	
	
	private String name;
	private String launchDate;
	
	public Ship()
	{
		this.name = "unnamed";
		this.launchDate = "01/01/1990";
	}
	public Ship(String xName, String xlaunchDate)
	{
		this.name = xName;
		this.launchDate =(launchDate);
	}
	
	//accessor for name
	public String getName()
	{
		return name;
	}
	//mutator for name
	public void setName(String xName)
	{
		this.name = xName;
	}
	//accessor for launch date
	
	public String getLaunchDate()
	{
		return launchDate;
	}
	
     //mutator for launch date
	public void setLaunchDate(String xlaunchDate)
	{
		this.launchDate = xlaunchDate;
	}
	public String writeOutput()
	{
		return "Ship name" + name+"|Launch Date: "+launchDate;
	}
}