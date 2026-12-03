package basicjavapkg;

import java.util.Scanner;

public class Palindrome {
	
		public static void main(String[] args) {
			Scanner sc= new Scanner(System.in);
			System.out.println("Enter a string: ");
			String s= sc.next();
			char[] c= s.toCharArray();
			String reverse="";
			//for each loop
			for(char temp : c) {
				reverse= temp+reverse;
			}
			
			System.out.println("Reversed string : "+reverse);
			
			if(s.equals(reverse)) {
				System.out.println("String is Palindrome");
			}
			else {
				System.out.println("String is Not Palindrome");	
			}
	}

}
