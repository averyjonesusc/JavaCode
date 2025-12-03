public class Concert {
	
	private String BandName;
	private int capacity;
	private int NumTicketsSoldByPhone;
	private int NumTicketsSoldAtVenue;
	private double PriceofTicketByPhone;
	private double PriceofTicketAtVenue;
	

	//default constructor
	
	public Concert ()
	{
		this.BandName = "no name yet";
		this.capacity = 0;
		this.NumTicketsSoldByPhone = 0;
		this.NumTicketsSoldAtVenue = 0;
		this.PriceofTicketByPhone = 0;
		this.PriceofTicketAtVenue = 0;
	}
	//parameterized constructor
	public Concert (String xBandName, int xCapacity, double xPriceByPhone, double PriceAtVenue)
	{
		
	}
	//parameterized constructor
	public Concert (String xBandName, int xCapacity, int xNumOfTicketsSoldByPhone, int NumOfTicketsSoldByVenue, double xPriceofTicketByPhone, double xPriceofTicketAtVenue)
	{
		
	}
	
	//accessor
	
	public String getBandName ()
	{
		return this.BandName;
	}
	
	public int getCapacity()
	{
		return this.capacity;
	}
	
	public int getNumTicketsSoldByPhone()
	{
		return this.NumTicketsSoldByPhone;
	}
	
	public int getNumTicketsSoldAtVenue()
	{
		return this.NumTicketsSoldAtVenue;
	}
	
	public double getPriceOfTicketByPhone()
	{
		return this.PriceofTicketByPhone;
	}
	
	public double getPriceOfTicketAtVenue()
	{
		return this.PriceofTicketAtVenue;
	}
	
	//mutator
	
	public void setBandName(String xBandName)
	{
		 this.BandName = xBandName;
	}
	
	public void setCapacity(int xCapacity)
	{ 
		if (xCapacity >= totalNumberOfTicketsSold())
		{
			this.capacity = xCapacity;

		} else 
		{
		System.out.println("Capacity cannot be less than tickets already sold !");	
		}
		
	}
	

	public void setPriceAtVenue(double xPriceOfTicketAtVenue)
	{
		if(xPriceOfTicketAtVenue >=0)
		{
			this.PriceofTicketAtVenue = xPriceOfTicketAtVenue;
		} else
		{
			System.out.println("Invalid price entered!");
		}
	}
	
	public void setPriceOfTicketByPhone(double xPriceTicketByPhone)
	{
		if (xPriceTicketByPhone >=0)
		{
			this.PriceofTicketByPhone = xPriceTicketByPhone;
		} else
		{
			System.out.println("Invalid price entered!");
		}

	}
	//methods
	
	public int totalNumberOfTicketsSold()
	
	{
		return NumTicketsSoldByPhone +  NumTicketsSoldAtVenue;
	}
	
	public int ticketsRemaining()
	{
		return capacity - totalNumberOfTicketsSold();
	}
	
	public void buyTicketsAtVenue(int num)
	{
		if (num>0 && totalNumberOfTicketsSold()+num <= capacity)
		{
			NumTicketsSoldAtVenue += num;
		}
		
	}
	
	public void buyTicketsByPhone(int num)
	{
		if (num > 0 && totalNumberOfTicketsSold()+num <= capacity)
		{
			NumTicketsSoldByPhone += num;
		}
		else 
		{
			System.out.println("Not enough tickets remaining");
		}
	}
	
	public double totalSales()
	{
		return (NumTicketsSoldByPhone *PriceofTicketByPhone)+(NumTicketsSoldAtVenue*PriceofTicketAtVenue);
	}
}