package controlFlowState;

import java.util.Scanner;

public class TestIfElse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter The Marks : ");
//		int marks = sc.nextInt();
//
//		if (marks >= 35) {
//			System.out.println("Student is Pass");
//		} else {
//			System.out.println("Student is Fail");
//		}

		System.out.print("Enter Number : ");
		int number = sc.nextInt();
		if (number % 2 == 0) {
			System.out.println("Number is Even");
		} else {
			System.out.println("Number is Odd");
		}
	}

}
