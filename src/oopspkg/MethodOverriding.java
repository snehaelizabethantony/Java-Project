package oopspkg;

class Parentt{
	public void job()
	{
		System.out.println("Doctor");
	}
	
	public void education()
	{
		System.out.println("MD");
	}
}
class Son extends Parentt{

	@Override
	public void job() {
		System.out.println("Engineer");
		super.job();
	}

	@Override
	public void education() {
		System.out.println("Mtech");
		super.education();
	}
	
}

public class MethodOverriding {

	public static void main(String[] args) {
		
		Son ob = new Son();
		ob.job();
		ob.education();
		

	}

}
