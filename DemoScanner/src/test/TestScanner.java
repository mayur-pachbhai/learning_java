package test;

import java.util.Scanner;

public class TestScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int num1,num2;
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter First Number : ");
		int num1 = sc.nextInt();
		
		System.out.print("Enter Second Number : ");
		int num2 = sc.nextInt();
		
		System.out.println("Addition : "+(num1+num2));
	}

}
