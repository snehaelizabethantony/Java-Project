package basicjavapkg;

public class Swaptask {

	public static void main(String[] args) {
		int a=40, b=30;
		// swapping no using temporary variable/Assignment operators
		
		System.out.println("Value a before swapping= "+a);
		System.out.println("Value b before swapping= "+b);
		
		int temp=a;
		a=b;
		b=temp;
	
		System.out.println("Value a after swapping= "+a);
		System.out.println("Value b after swapping= "+b);
	}

}
