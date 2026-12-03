package basicjavapkg;

public class SwappingTask {

	public static void main(String[] args) {
		int a=40, b=30;
	// swapping no using Arithmetic operators

		a+=b;//a=70
		b=a-b;//70-30=40
		a=a-b;//70-40=30
		
		System.out.println("Value a after swapping= "+a);
		System.out.println("Value b after swapping= "+b);
		
	}

}
