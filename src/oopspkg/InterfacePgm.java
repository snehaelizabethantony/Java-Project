package oopspkg;

interface BikeAcceleration{
	public void bikeAcc();
}

interface Bike extends BikeAcceleration{
	public void wheels();
}

class Yamaha implements Bike{

	@Override
	public void bikeAcc() {
		System.out.println("Yamasha Acceleration");
		
	}

	@Override
	public void wheels() {
		System.out.println("Yamaha wheels");
		
	}
	
}
public class InterfacePgm {

	public static void main(String[] args) {
		
		Yamaha ob= new Yamaha();
		ob.bikeAcc();
		ob.wheels();
		
	}

}
