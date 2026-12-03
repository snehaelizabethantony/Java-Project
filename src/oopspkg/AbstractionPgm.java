package oopspkg;

abstract class Car{
	abstract public void speed();
	abstract public void mileage();
}

class Kia extends Car{

	@Override
	public void speed() {
		System.out.println("Kia Speed");
	}

	@Override
	public void mileage() {
		System.out.println("Kia mileage");
		
	}
	
}
class Honda extends Car{

	@Override
	public void speed() {
		System.out.println("Honda Speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("Honda mileage");
		
	}
	
}
public class AbstractionPgm {

	public static void main(String[] args) {
		
		Kia ob= new Kia();
		ob.speed();
		ob.mileage();
		
	}

}
