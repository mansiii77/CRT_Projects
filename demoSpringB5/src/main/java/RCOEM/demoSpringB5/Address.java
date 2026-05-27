package RCOEM.demoSpringB5;

public class Address {

	private String street;
	private String city;
	
	public Address()
	{
		super();
	}
	
	public Address(String street , String city)
	{
		this.street = street;
		this.city=city;
	}
	public String getStreet()
	{
		return street;
	}
	public void setStreet(String street)
	{
		this.street = street;
	}
	public String getcity()
	{
		return city;
	}
	public void setcity(String city)
	{
		this.city = city;
	}
	public String toString()
	{
		return "Address { Street =" + street + ", city = " +city + "}";
	}
}
