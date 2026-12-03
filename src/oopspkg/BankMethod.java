package oopspkg;

import java.util.Scanner;

interface Bank{
	public void accountDetails();
	public void balance();
	public void withdraw();
	public void deposit();
}

class SBI implements Bank{
	
    Scanner sc= new Scanner(System.in);
    
    int balance=100000;
    int accntNum;
    int withdraw;
    int deposit;
    String bankName="SBI";
    
	@Override
	public void accountDetails() {
		System.out.println("Enter your account no: ");
		accntNum=sc.nextInt();
		System.out.println("Your account details: "+accntNum+"\n"+"Bank Name: " +bankName+"\n"+"Balance: "+balance);
		
	}

	@Override
	public void balance() {
		System.out.println("Your current balance is : "+balance);
		
	}

	@Override
	public void withdraw() {
		System.out.println("Enter the amount for withdrawal: ");
		withdraw=sc.nextInt();
		balance=balance-withdraw;
		System.out.println("Your current balance: "+balance);
		
	}

	@Override
	public void deposit() {
		System.out.println("Enter deposit amount: ");
		deposit=sc.nextInt();
		balance=balance+deposit;
		System.out.println("Your current balance: "+balance);		
		
	}
	
}

public class BankMethod {

	public static void main(String[] args) {

		SBI ob= new SBI();
		ob.accountDetails();
		ob.balance();
		ob.withdraw();
		ob.deposit();

	}

}
