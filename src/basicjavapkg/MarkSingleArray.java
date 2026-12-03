package basicjavapkg;

import java.util.Scanner;

public class MarkSingleArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Array Size: ");
		int size = sc.nextInt();
		
		int[] marks = new int[size];
		
		System.out.println("Enter marks: ") ;
	
		for(int i=0; i < size; i++) {
			marks[i]=sc.nextInt();
		}
		
		System.out.println("Marks entered are: ");
		for(int i=0; i<size;i++) {
			System.out.println(marks[i]);
		}
		
		sc.close();
		
	}

}
