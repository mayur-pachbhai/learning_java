package controlFlowstate;
import java.util.Scanner;
public class NestedIfElse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
// 3.
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter first num1 : ");
//		int num1 = sc.nextInt();
//		System.out.println("Enter first num2 : ");
//		int num2 = sc.nextInt();
//		System.out.println("Enter first num3 : ");
//		int num3 = sc.nextInt();
//		
//		if(num1<num2) {
//			if(num1<num3) {
//				System.out.println("num1 is smallest");
//			}else {
//				System.out.println("num3 is smallest");
//			}
//		}else {
//			if(num2<num3) {
//				System.out.println("num2 is smallest");
//			}else {
//				System.out.println("num3 is smallest");
//			}
//		}
		
		
// 20.  
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age : ");
		int age = sc.nextInt();
		
		if(age>0) {
			if(age<=60) {
				if(age<18) {
				System.out.println("Child");
			}else {
				System.out.println("Adult");
			}
			}else {
				System.out.println("Senior Citizens");
			}
		}else {
			System.out.println("Enter valid age");
		}
	}

}
