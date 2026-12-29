package forLoop;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int num = sc.nextInt();

		int first = 0;
		int second = 1;
		int next;
		System.out.print(first);
		System.out.print(" " + second);
		for (int i = 2; i <= num; i++) {
			next = first + second;
			System.out.print(" " + next);

			first = second;
			second = next;
		}
	}

}
