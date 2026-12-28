package bitwiseOperator;

public class TestBitwise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Bitwise Operator
		int a = 5, b=3;
		System.out.println("Bitwise AND(a&b) : "+(a&b));
		System.out.println("Bitwise OR(a|b) : "+(a|b));
		System.out.println("Bitwise NOT(~a) : "+(~a));
		System.out.println("Bitwise XOR(a^b) : "+(a&b));
		
		//Shift Operator
		int c=6;
		System.out.println("Right Shift(a>>b) : "+(c>>1));
		System.out.println("Left Shift(a<<b) : "+(c<<1)); 
		
	}

}
