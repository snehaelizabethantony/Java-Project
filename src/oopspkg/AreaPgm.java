package oopspkg;

public class AreaPgm {
	
	       // Area of square
			public void square()
			{
				int a=10;
				int s= a*a;
				System.out.println("Square Area: "+s);
			}
			
			//Area of rectangle
			public int rect()
			{
				int l=20, b=10;
				int r=l*b;
				return r;	
			}
			
			//Area of triangle
			public void tri(int b, int h)
			{
				double t=0.5*b*h;
				System.out.println("Triangle Area: "+t);
			}
			
			//Area of circle
			public double cir(int r) {
				double c= 3.14*r*r;
				return c;
				
			}
						
	public static void main(String[] args) {
		AreaPgm ob= new AreaPgm();
		ob.square();
		System.out.println("Rectangle Area: "+ob.rect());
		ob.tri(5,3);
		System.out.println("Circle Area: "+ob.cir(6));
		
	}

}
