package controlstmnts;

public class LargestNoPgm {

	public static void main(String[] args) {
		// using else if
		int a=40, b=35, c=52;
		
		if(a>b && a>c) {
			System.out.println("Largest no is A:"+a);	
		}
		else if(b>a && b>c){
			System.out.println("Largest no is B: "+b);
		}
		else {
			System.out.println("Largest no is C: "+c);
		}

	}

}
