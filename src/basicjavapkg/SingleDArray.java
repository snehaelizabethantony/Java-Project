package basicjavapkg;

public class SingleDArray {

	public static void main(String[] args) {
		// Single Dimensional string array

		String[] fruits= new String[4];
		fruits[0]="Apple";
		fruits[1]="Orange";
		fruits[2]="Mango";
		fruits[3]="Grapes";
		//fruits[4]="Grapes";
		
		/*
		 for(int i=0; i<4;i++) {
			System.out.println(fruits[i]);
		}
		*/
		//for each loop
		for(String t: fruits) {
			System.out.println(t);
		}
		
	}

}
