package whileLoop;

import java.util.Scanner;

public class CheckPalindromNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number : ");
		int num = sc.nextInt();
		int temp = num;
		int rem, rev=0;
		
		while(num>0) {
			rem = num%10;
			rev = rev*10+rem;
			num = num/10;
		}
//		if(temp==rev) {
//			System.out.println("Number is Palindrome");
//		}else {
//			System.out.println("Not a palindrome");
//		}
		
		System.out.println(rev);
	}

}
