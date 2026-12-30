package controlFlowState;
import java.util.Scanner;
public class TestSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number1 : ");
		int num1 = sc.nextInt();
		
		System.out.print("Enter Number2 : ");
		int num2 = sc.nextInt();
		
//		
//		System.out.print("Enter Choice : ");
//		char symbol = sc.next().charAt(0);
//		
//		switch(symbol) {
//		case '+':
//			System.out.println("Addition : "+ (num1+num2));
//			break;
//		case '-':
//			System.out.println("Substraction : "+ (num1-num2));
//			break;
//		case '/':
//			System.out.println("Division : "+ (num1/num2));
//			break;
//		case '*':
//			System.out.println("Multiplication : "+ (num1*num2));
//			break;
//		case '%':
//			System.out.println("Remender : "+ (num1%num2));
//			break;
//		default:	
//			System.out.println("Invalid choice");
//		}
		
		
		sc.nextLine();
		System.out.print("Enter Choice : ");
		String symbol = sc.nextLine();
		
		switch(symbol) {
		case "Add":
			System.out.println("Addition : "+ (num1+num2));
			break;
		case "Sub":
			System.out.println("Substraction : "+ (num1-num2));
			break;
		case "Div":
			System.out.println("Division : "+ (num1/num2));
			break;
		case "Mult":
			System.out.println("Multiplication : "+ (num1*num2));
			break;
		case "Mod":
			System.out.println("Remender : "+ (num1%num2));
			break;
		default:	
			System.out.println("Invalid choice");
		}
	}

}
