package oopspkg;
/*
 Constructors is a special type of method.
 Constructor name should be same as class name.
 */

   public class ConstructorPgm {
		int empId;
		String empName;
		String empDesgn;
		
	public ConstructorPgm(int empId, String empName, String empDesgn)
	{
		this.empId=empId;
		this.empName=empName;
		this.empDesgn=empDesgn;
	}


	public void displayDetails() {
		System.out.println("Employee Id: "+empId);
		System.out.println("Employee Name: "+empName);
		System.out.println("Employee Designation: "+empDesgn);
	}

	public static void main(String[] args) {
		ConstructorPgm emp= new ConstructorPgm (101,"Anu","Tester");
		emp.displayDetails();	
	}

}
