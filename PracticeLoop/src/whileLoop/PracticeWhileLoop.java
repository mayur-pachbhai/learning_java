package whileLoop;

import java.util.Scanner;

public class PracticeWhileLoop {

	public static void main(String[] args) {

//	Print even and odd Number	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int n = sc.nextInt();
		int i = 1;
		while (i <= n) {
			if (i % 2 == 0) {
				System.out.println(i + " is even number");
			} else {
				System.out.println(i + " is odd number");
			}
			i++;
		}

	}
}




// Factorial of Number
//		Scanner sc= new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int n = sc.nextInt();
//		int i=1;
//		int fact = 1;
//		while(i<=n) {
//			fact*=i;
//			i++;
//		}
//		System.out.println(fact);
//			
//			
//		}
//	}		

//	Table of Number	
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int n = sc.nextInt();
//		int i = 1;
//		while (i <= 10) {
//			System.out.println(n + "*" + i + "=" + (n * i));
//			i++;
//		}
//
//	}
//}

// Cube of Numbers
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int n = sc.nextInt();
//		int i = 1;
//		while (i <= n) {
//			System.out.println(i * i * i);
//			i++;
//		}
//
//	}
//}

//	Square of Numbers	
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int n = sc.nextInt();
//		int i = 1;
//		while (i <= n) {
//			System.out.println(i * i);
//			i++;
//		}
//
//	}
//}

//	Sum of N Number	
//		Scanner sc= new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int n = sc.nextInt();
//		int i=1;
//		int sum = 0;
//		while(i<=n) {
//			sum+=i;
//			i++;
//		}
//		System.out.println(sum);
//			
//			
//		}
//	}

//	Sum of Odd Number	
//		Scanner sc= new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int n = sc.nextInt();
//		int i=1;
//		int sum = 0;
//		while(i<=n) {
//			if (i%2!=0) {
//				sum+=i;
//			}
//			i++;
//		}
//		System.out.println(sum);
//		
//		
//	}
//}
//		

//	Sum of Even numbers
//		int i=1;
//		int sum =0;
//		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter number : ");
//		int n = sc.nextInt();
//		while(i<=n) {
//			if (i%2==0) {
//				sum+=i;
//			}
//			i++;
//		}
//		System.out.println(sum);
//
//	}
//
//}
