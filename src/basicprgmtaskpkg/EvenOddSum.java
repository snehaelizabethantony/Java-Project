package basicprgmtaskpkg;

import java.util.Scanner;

public class EvenOddSum {

	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        int a = 0;
        int b = 0;
        int rem;
        
        while(n > 0)
        {
        	rem = n % 10;
        	
        	if(rem % 2 == 0) {
        		a = a + rem;
        	}
        	else {
        		b = b+ rem;
        	}
        	
        	n = n / 10; 
        }
        
        System.out.println("Sum of even digits: " + a);
        System.out.println("Sum of odd digits: " + b);

	}

}
