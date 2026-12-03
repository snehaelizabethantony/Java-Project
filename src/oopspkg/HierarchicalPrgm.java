package oopspkg;

class Member{
	String name;
	int age;
	long phoneno;
	String address;
	
	public void printDetails() {
		System.out.println("Enter name : "+name);
		System.out.println("Enter age : "+age);
		System.out.println("Enter phone no : "+phoneno);
		System.out.println("Enter address : "+address);
	}
}	
	class Employe1 extends Member{
		String memberSpecliazation;
	}
	
	class Manager extends Member{
		String department;
	}


public class HierarchicalPrgm {

	public static void main(String[] args) {
		
		Employe1 ob= new Employe1();
		ob.name="aami";
		ob.age=10;
		ob.phoneno=904657578;
		ob.address="Home";
		ob.printDetails();
		System.out.println(ob.memberSpecliazation="testing");
		
		
		

	}

}
