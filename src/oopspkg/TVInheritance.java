package oopspkg;
class TVRemote
{
	public void channel() 
	{
		System.out.println("Channel up and down");
	}
	public void volume()
	{
		System.out.println("Volume up and down");
	}
}

class SmartTVRemote extends TVRemote
{
	public void ottPlatform() 
	{
		System.out.println("OTT");
	}
	public void wifi()
	{
		System.out.println("Wifi");
	}
}

class TV extends SmartTVRemote
{
	public void resolution()
	{
		System.out.println("Resolution");
	}
}
public class TVInheritance {

	public static void main(String[] args) {
		
		TV ob= new TV();
		ob.resolution();
		ob.ottPlatform();
		ob.wifi();
		ob.channel();
		ob.volume();
		

	}

}
