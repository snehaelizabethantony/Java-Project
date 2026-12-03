package controlstmnts;

public class NestedForLoopPgm {

	public static void main(String[] args) {
		// Nested For Loop
		/* Syntax:
		 for (initialization1; condition1; update1) {
             // Outer loop statements (optional)
         for (initialization2; condition2; update2) {
           // Inner loop statements (executes completely for each iteration of the outer loop)
           }
           // Outer loop statements (optional)
           } */
		
		for(int i=1;i<=3;i++) {
			for(int j=1; j<=3; j++) {
				System.out.print("# ");
			}
			System.out.println();
		}
		
	}

}
