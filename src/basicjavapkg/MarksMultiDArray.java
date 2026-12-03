package basicjavapkg;

import java.util.Scanner;

public class MarksMultiDArray {

	public static void main(String[] args) {
		
       Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter no of rows: ");
		int row = sc.nextInt();
		
		System.out.print("Enter no of col: ");
		int col = sc.nextInt();
		
		int[][] marks = new int[row][col];
		
		System.out.println("Enter marks: ") ;
		
         for(int i=0;i<row;i++) {
			
			for(int j=0; j<col; j++) {
				
				marks[i][j]=sc.nextInt();
			}
         }
			
			System.out.println("Marks entered are: ");
			
			for(int i=0;i<row;i++) {
				
				for(int j=0; j<col; j++) {
					
					System.out.println(marks[i][j]);
				}
			}
			
		sc.close();

	}
}
