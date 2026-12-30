package test;

import java.util.Scanner;

public class AllDataTypes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc =new Scanner(System.in);
		
//		String-Single word
		System.out.print("Enter the name : ");
		String name = sc.next();
		
//		String-complete line
		sc.nextLine();
		System.out.print("Enter the Full Name : ");
		String fullName = sc.nextLine();
		
		
//		integer
		System.out.print("Enter the Age : ");
		int age = sc.nextInt();
		
//		Float
		System.out.print("Enter the Height : ");
		float height = sc.nextFloat();
		
//		Double
		System.out.print("Enter the Weight : ");
		double weight = sc.nextDouble();
		
//		Long
		System.out.print("Enter the Adhar no : ");
		long adhar = sc.nextLong();
		
//		Boolean
		System.out.print("Enter the Status : ");
		boolean status = sc.nextBoolean();
		
//		short
		System.out.print("Enter the Roll Number : ");
		short rollNo = sc.nextShort();
		
//		Character
		System.out.print("Enter the Gender : ");
		char gender = sc.next().charAt(0);
		
		
//		Display data
		System.out.println("Name is : "+name);
		System.out.println("Full Name is : "+fullName);
		System.out.println("Age is : "+age);
		System.out.println("Height is : "+height);
		System.out.println("Weight is : "+weight);
		System.out.println("Adhar no is : "+adhar);
		System.out.println("Status is : "+status);
		System.out.println("Roll Number is : "+rollNo);
		System.out.println("Gender is : "+gender);
	}
	

}
