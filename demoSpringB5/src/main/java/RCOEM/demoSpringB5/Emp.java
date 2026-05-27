package RCOEM.demoSpringB5;

public class Emp {
	
	private Address address;
	public Emp()
	{
		super();
	}

	public Emp(Address address)
	{
		this.address = address;
	}
	public Address getAddress()
	{
		return address;
	}
	public void setaddress(Address address)
	{
		this.address = address;
	}
	public String toString()
	{
		return "Emp { address =" + address +  "}";
	}
}

