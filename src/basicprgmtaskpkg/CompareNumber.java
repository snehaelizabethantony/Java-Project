package basicprgmtaskpkg;

public class CompareNumber {

	public static void main(String[] args) {
		int a = 1000;
        int b = 570;

        boolean isGreater = a > b;
        boolean isLess = a < b;
        boolean isEqual = a == b;
        boolean isNotEqual = a != b;

        System.out.println("Is a greater than b? (a > b): " + isGreater);
        System.out.println("Is a less than b? (a < b): " + isLess);
        System.out.println("Is a equal to b? (a == b):  " + isEqual);
        System.out.println("Is a not equal to b? (a != b): " + isNotEqual);
    

	}

}
