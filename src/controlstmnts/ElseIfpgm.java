package controlstmnts;

public class ElseIfpgm {
	public static void main(String[] args) {
		/* DECISION STATEMENT - ELSE IF
		 * used to check multiple conditions
		 * also known as else if ladder
		 * Syntax: 
		 if (condition1){
		 print()
		 }
		 else if(condition2){
		 print()
		 }
		 else{
		 print()
		 }	 
		 */
		
		int a= 9;
		
		if(a==0) {
			System.out.println("Number is zero");
		}
		else if(a>0)
		{
			System.out.println(a+ " is a positive no");
		}
		else {
			System.out.println(a+ " is a negative no");
		}

	}
}
