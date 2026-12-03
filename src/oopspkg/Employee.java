package oopspkg;

public class Employee {
	int empId;
	String empName;
	String empDesgn;

public void displayDetails() {
	System.out.println("Employee Id: "+empId);
	System.out.println("Employee Name: "+empName);
	System.out.println("Employee Designation: "+empDesgn);
}

	public static void main(String[] args) {
		
		Employee emp1= new Employee();
		emp1.empId= 101;
		emp1.empName="Sneha";
		emp1.empDesgn="Test Analyst";
		emp1.displayDetails();
		
		Employee emp2= new Employee();
		emp2.empId= 102;
		emp2.empName="Joy";
		emp2.empDesgn="Doctor";
		emp2.displayDetails();
		

	}

}