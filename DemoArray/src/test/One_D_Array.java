package test;

import java.util.Scanner;

public class One_D_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int num[]= {20,30,10,50,40};
//		
//		for(int i=0; i<num.length;i++) {
//			System.out.print(num[i]+" ");
//		}
//		
//		for(int n:num) {
//			System.out.print(n+" ");
//		}
		
		
//	User Define Array	
//		Scanner sc = new Scanner(System.in);
//		int num[] = new int[5];
//		for(int i=0; i<5;i++) {
//			System.out.print("Enter Number : ");
//			num[i] = sc.nextInt();
//		}
//		for(int i=0; i<num.length;i++) {
//			System.out.print(num[i]+" ");
//		}
		
//	Addition of all element of arr
		Scanner sc = new Scanner(System.in);
		int num[] = new int[5];
		int sum = 0;
		for(int i=0; i<5;i++) {
			System.out.print("Enter Number : ");
			num[i] = sc.nextInt();
		}
		for(int i=0; i<num.length;i++) {
			sum = sum+num[i];
		}
		System.out.print("Sum of elements is : "+sum);
		
	}

}
