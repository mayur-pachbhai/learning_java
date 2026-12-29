package forLoop;
import java.util.Scanner;
public class CheckPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int num = sc.nextInt();
		int count= 0;
		if(num<=1) {
			System.out.println("Number is not Prime");
		}else {
			for(int i=1; i<=num;i++) {
				if(num%i==0) {
					count++;
				}
			}
			
			if(count==2) {
				System.out.println("number is Prime");
			}else {
				System.out.println("Number is not prime");
			}
		}
	}

}
