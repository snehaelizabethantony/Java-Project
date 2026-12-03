package basicjavapkg;

public class Operatorspgm {

	public static void main(String[] args) {
		// Operators
		
		//Arithmetic operators: +,-,*,/,%
		
		int a=40, b=20;
		
		System.out.println("Value of a+b = "+(a+b));
		System.out.println("Value of a-b = "+(a-b));
		System.out.println("Value of a*b = "+(a*b));
		System.out.println("Value of a/b = "+(a/b));
		System.out.println("Value of a%b = "+(a%b));
		
		
		//other example
		
		System.out.println(5+9+"L"+25+30);//14L2530 as after concat operation other operator work as concat 
		System.out.println(5+9+"L"+(25+30));
		
		//Relational operators: ==,>,<,>=,<=,!=
		System.out.println("Value of a==b = "+(a==b));
		System.out.println("Value of a>b = "+(a>b));
		System.out.println("Value of a<b = "+(a<b));
		System.out.println("Value of a>=b = "+(a>=b));
		System.out.println("Value of a<=b = "+(a<=b));
		System.out.println("Value of a!=b = "+(a!=b));
		
		//Assignment operators
		int c=a; //c=40
		System.out.println("Value of a+=b = "+(a+=b));//a=a+b, a=60
		System.out.println("Value of a-=b = "+(a-=b));//a=a-b, a=40
		System.out.println("Value of a*=b = "+(a*=b));//a=a*b, a=800
		System.out.println("Value of a/=b = "+(a/=b));//a=a/b

		//Logical operators: &&, ||,!		
//     A    B     A&&B   A||B    !A   !B
//     1    1      1      1      0     0
//     1    0      0      1      0     1
//     0    1      0      1      1     0
//     0    0      0      0      1     1
		
		String userName="Abc";
		String passWord="Abc123";
		
		System.out.println(userName=="Abcd"&& passWord=="Abc123");
		System.out.println(userName=="Abcd"|| passWord=="Abc123");
		System.out.println(!(userName=="Abcd"));
		
		//unary operators: ++ --> increment by 1, --  --> decrement by1
		
		int x=5;
		System.out.println(x++);//post increment, 5
		System.out.println(x);//6
		System.out.println(x--);//post increment, 6
		System.out.println(x);//5
		
		System.out.println(++x);//pre-increment, 6
		System.out.println(--x);//pre-decrement, 5
		
		//Ternary operator
		//variable name= condition?"exp1":"exp2:
		
		int c1=10, c2=20;
		String s= c1>c2?"c1 is greater":"c2 is greater";
		System.out.println(s);


	}

}
