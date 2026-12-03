package oopspkg;

public class MethodPgm {
	/*
	 Method is a block of code which specific task.
	 Syntax:
	 accessModifier returntype methodname()
	 {
	 code();
	 }
	 */
	
	// 1.Method without returntype & without parameter
	public void add()
	{
		int a=10, b=20;
		int c=a+b;
		System.out.println(c);
	}
	
	// 2.Method with returntype & without parameter
	public int sub()
	{
		int a=20, b=10;
		int c=a-b;
		return c;	
	}
	
	// 3.Method without returntype & with parameter
		public void mul(int a, int b)
		{
			int c=a*b;
			System.out.println(c);
		}
		
		//4.Method with returntype & with parameter
		public int div(int x, int y) {
			int z=x-y;
			return z;
			
		}
		
	public static void main(String[] args) {
		MethodPgm ob= new MethodPgm();
		ob.add();
		ob.sub();
		//int mark= ob.sub();
		//System.out.println(mark);
		System.out.println(ob.sub());
		ob.mul(100, 50);
		ob.mul(12, 5);
		System.out.println(ob.div(10,5));
	}

}
