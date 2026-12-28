package incrementDecrementOperator;

public class TestIncDecOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a= 10;
		int result1 =a++;
		int result2 = a--;
		System.out.println("Result1(a++) : "+(result1));
		System.out.println("Result2(a--) : "+(result2));
		
		int b=10;
		b++;
		System.out.println("b++ : "+b);
		b--;	
		System.out.println("b++ : "+b);
		
	}

}
