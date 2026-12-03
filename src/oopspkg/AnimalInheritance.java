package oopspkg;
class BasicAnimal
{
	public void eat() 
	{
		System.out.println("Basic Animal is eating");
	}
	public void sleep()
	{
		System.out.println("Basic Animal is sleeping");
	}
}

class Monkey extends BasicAnimal
{
	public void jump() 
	{
		System.out.println("Monkey is jumping");
	}
	public void bite()
	{
		System.out.println("Mokey is biting");
	}
}

class Human extends Monkey
{
	public void speak()
	{
		System.out.println("Human is speaking");
	}
}
public class AnimalInheritance {

	public static void main(String[] args) {
		
		Human ob= new Human();
		ob.speak();
		ob.jump();
		ob.bite();
		ob.eat();
		ob.sleep();
		

	}

}
