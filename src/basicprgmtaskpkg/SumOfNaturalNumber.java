package basicprgmtaskpkg;

public class SumOfNaturalNumber {

	public static void main(String[] args) {
		// Sum of natural nos
		
		int sum=0;
		
		for (int i = 1; i <= 10; i++) {
            sum += i; 
        }

		System.out.println("The sum of the first 10 natural no.s is: " + sum);

	}

}
