package basicjavapkg;

public class StringPgm {

	public static void main(String[] args) {
		// String Method
		
		String s="Hello";
		String s1="Hello Aug Batch";
		String s2="Welcome";
		
		System.out.println(s+s1);
		
		//concat()
		System.out.println(s.concat(s1));
		
		//equals()
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
		
		//toUpperCase() and toLowerCase()
		System.out.println(s2.toUpperCase());
		System.out.println(s.toLowerCase());
		
		//length()
		System.out.println(s.length());
		
		//contains()
		System.out.println(s1.contains(s));
		
		//trim()
		String s3="      Hi";
		System.out.println(s3);
		System.out.println(s3.trim());
        
		//replace()
		String s4= "Hello World";
		System.out.println(s4.replace("Hello", "Hi"));
		
		//startWith() and endsWith()
		System.out.println(s4.startsWith("Hello"));
		System.out.println(s4.endsWith("world"));//returns false as its case sensitive
		
		//toCharArray()
		char[] cArray= s4.toCharArray();
		//for each loop
		
		for(char temp : cArray) {
			System.out.println(temp);	
		}
		
		//split
		String greet="Welcome to Luminar";
		String[] grt= greet.split(" ");
		//for each
		for(String temp:grt) {
		 System.out.println(temp);	
		}

	}

}
