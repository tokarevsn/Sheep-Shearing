//Written by Sean Tokarev
public class Sheep implements Comparable<Sheep>{
	private String name;
	private int shearingTime;
	private int arrivalTime;
	
	public Sheep()
	{
		name = " ";
		shearingTime = 0;
		arrivalTime = 0;
	}
	public Sheep (String aName, int aShearingTime, int anArrivalTime)
	{
		this.name = aName;
		this.shearingTime = aShearingTime;
		this.arrivalTime = anArrivalTime;
	}
	
	public String getName()
	{
		return this.name;
	}
	public int getShearingTime()
	{
		return this.shearingTime;
	}
	public int getArrivalTime()
	{
		return this.arrivalTime;
	}
	public void setName(String aName)
	{
		this.name = aName;
	}
	public void setShearingTime(int aShearingTime)
	{
		this.shearingTime = aShearingTime;
	}
	public void setArrivalTime(int anArrivalTime)
	{
		this.arrivalTime = anArrivalTime;
	}
	
	public String toString()
	{
		return "Name: " + this.name + ", Shear Time: " + this.shearingTime + ", Arrival Time: " + this.arrivalTime;
	}
	public int compareTo(Sheep aSheep)
	{
		if(aSheep == null)
		{
			return -1;
		}
		if(this.shearingTime > aSheep.shearingTime)
		{
			return 1;
		}
		else if(this.shearingTime < aSheep.shearingTime)
		{
			return -1;
		}
		else
		{
			return (this.name.compareTo(aSheep.name));
		}
	}
}
