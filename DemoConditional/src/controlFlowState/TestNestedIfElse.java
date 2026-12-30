package controlFlowState;
import java.util.Scanner;
public class TestNestedIfElse {

	public static void main(String[] args) {
	
//		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter username : ");
//		String username = sc.nextLine();
//		System.out.print("Enter Password : ");
//		String password = sc.nextLine();
//		
//		if(username.equals("admin123")) {
//			if(password.equals("1234")) {
//				System.out.println("Login Successfully");
//			}else {
//				System.out.println("Invalid Password");
//			}
//		}else {
//			System.out.println("Invalid username");
//		}
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int number = sc.nextInt();

		if (number >= 0) {
			if (number == 0) {
				System.out.println("Number is Zero");
			} else {
				System.out.println("Number is Positive");
			}
		} else {
			System.out.println("number is Negative");
		}
	}

}
