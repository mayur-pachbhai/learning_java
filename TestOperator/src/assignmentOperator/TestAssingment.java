package assignmentOperator;

public class TestAssingment {

	public static void main(String[] args) {
		int a = 10;
		System.out.println("Original value - "+a);
		
		a+=5;
		System.out.println("Addition(a+=5) : "+a);
		
		a-=5;
		System.out.println("Substraction(a-=5) : "+a);
		
		a*=5;
		System.out.println("Multiplaction(a*=5) : "+a);
		
		a/=5;
		System.out.println("Division(a/=5) : "+a);
		
		a%=5;
		System.out.println("Modulo(a%=5) : "+a);
	}
}
