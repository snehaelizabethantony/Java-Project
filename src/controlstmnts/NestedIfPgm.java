package controlstmnts;

public class NestedIfPgm {

	public static void main(String[] args) {
		/* DECISION STATEMENT - NESTED IF 
		 * Syntax:
		 if (condition1){  
		 //execute if condition1 is true
		 if(condition2){/
		 / execute if both condition1 and condition2 are true
		 print()
		 }
		 else{ 
		 // execute if condition1 is true and condition2 is false
		 print()
		 }
		 }
		 else{ 
		 // if condition1 is false
		 print()
		 } 
		 */
		
		int age=25, weight=45;
		
		if(age>=18)//25>=18: True
		{
			if(weight>=50)//45>=50:False
				{
				System.out.println("Eligible for blood donation");
			    }
			else {
			 System.out.println("Not Eligible : Under weight");
			}
		}
		
		else {
			System.out.println("Not Eligible: Minor");
		}
	}

}
