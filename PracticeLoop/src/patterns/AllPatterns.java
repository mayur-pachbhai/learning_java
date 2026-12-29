 package patterns;
import java.util.Scanner;
public class AllPatterns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
// 1.
		/*  ****
		    ****
		    ****  */
		
//		for(int i=1; i<=3; i++) {
//			for(int j=1; j<=4; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
		
		
// 2.
		/*  *
		 	**
		    ***  */
		
//		for(int i=1; i<=3;i++) {
//			for(int j=1; j<=i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
		
		
// 3. 	
		/*  ***
	 		**
	 		*  	*/
		
//		for(int i=3; i>=1; i--) {
//			for(int j=1; j<=i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//		
		
		
// 3. 	
		/*  ***
			 **
			  *  	*/	
		
//		for(int i=1; i<=3; i++) {
//			for(int j=1; j<i;j++) {
//				System.out.print(" ");
//			}
//			for(int k=3; k>=i;k--) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
		//		OR
		
//		for(int i=3; i>=1; i--) {
//			for(int j=3; j>=1;j--) {
//				if(i>=j) {
//					System.out.print("*");
//				}else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//		}
		
		
//		
//		
		
//		for(int i=1; i<=5; i++) {
//			for(int j=1; j<=5; j++) {
//				if(i==1 || i==5 || j==1 || j==5) {
//					System.out.print("*");
//				}else {
//					System.out.print(" ");
//				}
//			}
//			System.out.println();
//		}
		
		
		
		
		for(int i=1; i<=3;i++) {
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		
		int k = 1;
		for(int i=1; i<=3;i++) {
			for(int j=1; j<=i; j++) {
				System.out.print(k);
				k++;
			}
			System.out.println();
		}
		
		
		for(int i=1; i<=3;i++) {
			for(int j=1; j<=i; j++) {
				System.out.print((char)('A'+(j-1)));
			}
			System.out.println();
		}
		
		
 		
		for(int i=3; i>=1; i--) {
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	
	}

}
