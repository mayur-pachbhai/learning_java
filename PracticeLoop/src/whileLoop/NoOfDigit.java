package whileLoop;

import java.util.Scanner;

public class NoOfDigit {

	public static void main(String[] args) {
//  Count no of digit
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter number : ");
//		int num = sc.nextInt();
//		int count =0;
//		while(num>0) {
//			num = num/10;
//			count++;
//			
//		}
//		System.out.println(count);
//		
		
//	Addition of digits in number
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number : ");
		int num = sc.nextInt();
		int sum =0;
		while(num>0) {
			sum=sum+(num%10);
			num = num/10;
			
			
		}
		System.out.println(sum);
		
	}

}
