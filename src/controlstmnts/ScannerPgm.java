package controlstmnts;

import java.util.Scanner;

public class ScannerPgm {

	public static void main(String[] args) {
		// Using Scanner Class
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter your First name: ");
		String firstName= sc.next();
		
		System.out.println("Enter your Last name: ");
		String lastName= sc.next();
		
		String fullName= firstName + lastName;
		System.out.println(fullName);
		

	}

}
