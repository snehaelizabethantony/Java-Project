package basicprgmtaskpkg;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		
       Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();
        
        int factorCount = 0; 
        
        if (n <= 1) {
            factorCount = 1; 
        } 
        else {
            int i = 2;
            while (i <= n / 2) {
                if (n % i == 0) {
                    factorCount++; 
                    break;        
                }
                i++;
            }
        }
        
        if (factorCount == 0) {
            System.out.println(n + " is a prime number.");
        } 
        else {
            System.out.println(n + " is not a prime number.");
        }
	

	}

}
