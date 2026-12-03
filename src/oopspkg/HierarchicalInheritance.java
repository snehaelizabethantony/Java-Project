package oopspkg;

class Animal{
	public void eatMethod() {
		System.out.println("Eat Method");
	}
	
	public void sleepMethod() {
		System.out.println("Sleep method");
	}
}

class Lion extends Animal{
	public void lionMethod() {
		System.out.println("Lion Method");		
	}
}

class Tiger extends Animal{
	public void tigerMethod() {
		System.out.println("Tiger Method");
	}
}

public class HierarchicalInheritance {

	public static void main(String[] args) {
		
		Lion ob = new Lion();
		ob.eatMethod();
		ob.sleepMethod();
		ob.lionMethod();
		
		Tiger ob1 = new Tiger();
		ob1.eatMethod();
		ob1.sleepMethod();
		ob1.tigerMethod();

	}

}
