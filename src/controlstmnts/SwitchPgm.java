package controlstmnts;

public class SwitchPgm {

	public static void main(String[] args) {
		/* DECISION STATEMENT - SWITCH
		 * Syntax:
		 * switch(expression) {
         case x:
           // code block
          break;
          case y:
           // code block
          break;
          default:
           // code block
           }
            */
		
		int n=1;
		
		switch(n) {
		
		case 1:
			System.out.println("Sunday");
			break;
		case 2:
			System.out.println("Monday");
			break;
		case 3:
			System.out.println("Tuesday");
			break;
		case 4:
			System.out.println("Wednesday");
			break;
		case 5:
			System.out.println("Thrusday");
			break;
		case 6:
			System.out.println("Friday");
			break;
		case 7:
			System.out.println("Saturday");
			break;
			
		default:
			System.out.println("Invalid Option");
		}
		
		
	}

}
