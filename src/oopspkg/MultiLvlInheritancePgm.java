package oopspkg;
//Multi Level Inheritance

class Dog
{
	public void dogMethod() 
	{
		System.out.println("Dog Details");
	}
}

class BabyDog extends Dog
{
  public void babyMethod()
  {
	  System.out.println("Baby Dog Details");
  }
}

class Pup extends BabyDog
{
	public void pupMethod() {
		System.out.println("Pup Details");
	}
}

public class MultiLvlInheritancePgm {

	public static void main(String[] args) {
		
		Pup ob= new Pup();
		ob.pupMethod();
		ob.babyMethod();
		ob.dogMethod();
		
	}

}
