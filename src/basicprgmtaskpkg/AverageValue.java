package basicprgmtaskpkg;

import java.util.Scanner;

public class AverageValue {

	public static void main(String[] args) {
		
     Scanner sc = new Scanner(System.in);
        
        int sum = 0;
        int count = 1; 
        
        System.out.println("Enter 10 integers:");
        
        while(count <= 10) {
            System.out.print("Enter number " + count + ": ");
            int n = sc.nextInt();
            
            sum = sum + n; 
            count++;       
        }
        

        double average = sum / 10.0; 
        
        System.out.println("Total Sum = " + sum);
        System.out.println("Average Value = " + average);
		

	}

}
