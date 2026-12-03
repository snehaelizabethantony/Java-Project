package oopspkg;

public class Encapsulation {
	
	private int stdId;
	private String stdName;
	private int stdAge;
	
	
	public int getStdId() {
		return stdId;
	}


	public void setStdId(int stdId) {
		this.stdId = stdId;
	}


	public String getStdName() {
		return stdName;
	}


	public void setStdName(String stdName) {
		this.stdName = stdName;
	}


	public int getStdAge() {
		return stdAge;
	}

	public void setStdAge(int stdAge) {
		this.stdAge = stdAge;
	}



	public static void main(String[] args) {
		
		//Encapsulation
		
		Encapsulation ob = new Encapsulation();
		ob.setStdId(101);
		ob.getStdId();
		System.out.println("Std Id:  "+ob.getStdId());
	}

}
