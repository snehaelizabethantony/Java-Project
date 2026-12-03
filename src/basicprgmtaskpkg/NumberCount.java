package basicprgmtaskpkg;

import java.util.Scanner;

public class NumberCount {

	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;

        char choice = 'y';
        
    
        while (choice == 'y' || choice == 'Y') {
            System.out.print("Enter a number: ");
            int number = sc.nextInt();
            
            if (number > 0) {
                positiveCount++;
            } else if (number < 0) {
                negativeCount++;
            } else {
                zeroCount++;
            }
            
            System.out.print("Do you want to enter another number? (y/n): ");
            choice = sc.next().charAt(0);
            
            System.out.println(); 
        }
        
        sc.close();
    
        System.out.println("Total Positive Numbers: " + positiveCount);
        System.out.println("Total Negative Numbers: " + negativeCount);
        System.out.println("Total Zeros: " + zeroCount);


	}

}
