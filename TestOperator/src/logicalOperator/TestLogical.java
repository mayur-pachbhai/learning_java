package logicalOperator;

public class TestLogical {

	public static void main(String[] args) {
		int a = 30, b=40, c=20;
//		Logical And
		System.out.println("a>b && a==b : "+(a>b && a==b));
		System.out.println("a>b && a<b : "+(a>b && a<b));
		System.out.println("a<c && a<b : "+(a<b && a<b));
		
//		Logical OR
		System.out.println("a>b || a==b : "+(a>b || a==b));
		System.out.println("a>b || a<b : "+(a>b || a<b));
		System.out.println("a<c || a<b : "+(a<b || a<b));

//		Logical Not
		System.out.println("!(a<c) : " +!(a<c));
		System.out.println("!(b>c) : " +!(b>c));
	}

}
