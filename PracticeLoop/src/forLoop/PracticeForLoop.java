package forLoop;

import java.util.Scanner;

public class PracticeForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		for(int i=1; i<=3; i++) {
//			for(int j=1; j< i; j++) {
//				System.out.print(" ");
//			}
//			for(int k=3;k>=i; k--) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int num = sc.nextInt();
//
//		int first = 0;
//		int second = 1;
//		int next;
//		System.out.print(first);
////		System.out.print(" " + second);
//		for (int i = 2; i <= num; i++) {
//			next = first + second;
//			if(next%2==0) {
//				System.out.print(" " + next);
//			}
//			
//
//			first = second;
//			second = next;
//		}
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int num = sc.nextInt();

		int first = 0;
		int second = 1;
		int next;
//		System.out.print(first);
		System.out.print(" " + second);
		
		for (int i = 2; i <= num; i++) {
			next = first + second;
			if(next%2!=0) {
				System.out.print(" " + next);
			}
			

			first = second;
			second = next;
		}
	}

}
