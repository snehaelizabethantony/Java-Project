package controlstmnts;

import java.util.Scanner;

public class ArmstrongNo {

	public static void main(String[] args) {
		
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp=n;
        
        int sum=0;
        int rem;
        
        while(n>0)
        {
        	rem= n%10; 
        	sum=sum+rem*rem*rem;
        	n=n/10;
        }
        
        if(temp==sum) {
        	System.out.println("Entered number is an armstrong number");
        }
        else {
        	System.out.println("Not an armstrong number");
        }    


	}

}
