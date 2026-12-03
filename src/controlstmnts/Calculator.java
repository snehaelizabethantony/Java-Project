package controlstmnts;

public class Calculator {

	public static void main(String[] args) {
		// Switch Statement
		
		int a=20, b=10;		
		char operator = '-'; 
		
		switch (operator) {
        case '+': 
        	System.out.println(a+b);
        	break;
        case '-': 
        	System.out.println(a-b);
        	break;
        case '*': 
        	System.out.println(a * b);
        	break;
        case '/': 
        	System.out.println(a / b);
        	break;
        	
        case '%': 
        	System.out.println(a % b);
        	break;
        	
       default:
    	   System.out.println("Invalid operator");
    	   
    }
		
	}

}
