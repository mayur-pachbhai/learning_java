package relationalOperator;

public class TestRelational {

	public static void main(String[] args) {
		int a= 10, b=5, c=10;
		System.out.println("a>b : "+ (a>b));
		System.out.println("b>c : "+ (a>c));
		System.out.println("c>a : "+ (b>a));
		
		System.out.println("a<b : "+ (a<b));
		System.out.println("b<c : "+ (a<c));
		System.out.println("c<a : "+ (b<a));
		
		System.out.println("a==b : "+ (a==b));
		System.out.println("b==c : "+ (a==c));
		System.out.println("c==a : "+ (b==a));
		
		System.out.println("a!=b : "+ (a!=b));
		System.out.println("b!=c : "+ (a!=c));
		System.out.println("c!=a : "+ (b!=a));
		
		System.out.println("a>=b : "+ (a>=b));
		System.out.println("b>=c : "+ (a>=c));
		System.out.println("c>=a : "+ (b>=a));
		
		System.out.println("a<=b : "+ (a<=b));
		System.out.println("b<=c : "+ (a<=c));
		System.out.println("c<=a : "+ (b<=a));

	}

}
