package controlFlowState;

import java.util.Scanner;

public class TestIfElseLadder {
	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter the marks : ");
//		int marks = sc.nextInt();

//		if (marks > 90 && marks <= 100) {
//			System.out.println("A Grade");
//		} else if (marks >= 75) {
//			System.out.println("B Grade");
//		} else if (marks >= 60) {
//			System.out.println("C Grade");
//		} else if (marks >= 35) {
//			System.out.println("D Grade");
//		} else {
//			System.out.println("Fail");
//		}
		
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Tempreture : ");
		int temp = sc.nextInt();
		if(temp > 50) {
			System.out.println("Very High tempreture");
		}else if (temp>40 && temp<=50) {
			System.out.println("Its hot today");
		}else if(temp>30 && temp <= 40) {
			System.out.println("Its Normal today");
		}else if(temp > 20 && temp <=30) {
			System.out.println("Its cold today");
		}else if(temp > 10 && temp <=20) {
			System.out.println("Its very cold today");
		}else {
			System.out.println("Its freezy today");
		}
	}
}
