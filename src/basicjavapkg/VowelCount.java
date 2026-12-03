package basicjavapkg;

import java.util.Scanner;

public class VowelCount {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s= sc.next();
		char[] c= s.toCharArray();
		int vowelCount=0;
		
		//for each loop
		
		for(char temp:c)
		{
			if(temp=='a'|| temp=='e'|| temp=='i'|| temp=='o'|| temp=='u') {
				vowelCount++;
				
			}
		}
		System.out.println("Total no of vowel in entered string : "+vowelCount);
	}

}
