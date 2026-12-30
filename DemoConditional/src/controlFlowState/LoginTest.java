package controlFlowState;

import java.util.Scanner;

public class LoginTest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter username : ");
		String username = sc.nextLine();

		System.out.print("Enter Password : ");
		String password = sc.nextLine();

		if (username.equals("admin") && password.equals("123")) {
			System.out.println("Login Successfully");
		} else {
			System.out.println("Invalid username or password");
		}

	}

}
