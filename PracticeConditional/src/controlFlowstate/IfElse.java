package controlFlowstate;

import java.util.Scanner;

public class IfElse {

	public static void main(String[] args) {
// 1. Positive Negative
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int number = sc.nextInt();
//
//		if (number >= 0) {
//			System.out.println("Number is Positive");
//		} else {
//			System.out.println("Number is negative");
//		}

// 2. Even Or Odd		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int number = sc.nextInt();
//		if(number%2==0) {
//			System.out.println("number is Even");
//		}else {
//			System.out.println("Number is odd");
//		}

// 3. Voting Eligibility:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Age : ");
//		int age = sc.nextInt();
//		if(age>=18){
//			System.out.println("Eligible for vote");
//		}else {
//			System.out.println("Not eligible for vote");
//		}

// 4. Pass or Fail: 		
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Marks : ");
//		int marks = sc.nextInt();
//		if(marks>=35){
//			System.out.println("Student is pass");
//		}else {
//			System.out.println("Student is fail");
//		}

// 5. Greater Number:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter number1 : ");
//		int num1 = sc.nextInt();
//		System.out.println("Enter number2 : ");
//		int num2 = sc.nextInt();
//		if(num1>num2){
//			System.out.println("Number1 is greater");
//		}else {
//			System.out.println("Number2 is greater");
//		}

// 6. Divisible by 5:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int number = sc.nextInt();
//		if(number%5==0) {
//			System.out.println("number is divisible by 5");
//		}else {
//			System.out.println("Number is not divisible by 5");
//		}

// 7. Eligible for Driving Licence: 
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Age : ");
//		int age = sc.nextInt();
//		if(age>=18){
//			System.out.println("Eligible for driving licence");
//		}else {
//			System.out.println("Not eligible for driving licence");
//		}

// 8. Login System: 
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Password : ");
//		String password = sc.nextLine();
//		if(password.equals("Java123")){
//			System.out.println("Login successfully");
//		}else {
//			System.out.println("invalid password");
//		}

// 9. Discount Eligibility: 
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Amount : ");
//		int amount = sc.nextInt();
//		if(amount>=5000){
//			System.out.println("10% discount");
//		}else {
//			System.out.println("No Discount");
//		}

// 10. ATM Withdrawal: 
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter account balance : ");
//		int acBalance = sc.nextInt();
//		System.out.println("Enter withdrawal amount : ");
//		int wAmount = sc.nextInt();
//		if(acBalance<wAmount){
//			System.out.println("Insufficient balance");
//		}else {
//			System.out.println("Withdrawl Successfully");
//		}

// 11. Leap Year: 	
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Year : ");
//		int year = sc.nextInt();
//		if(year%4==0) {
//			System.out.println("Leap year");
//		}else {
//			System.out.println("not a leap year");
//		}

// 12. Vowel or Consonant:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter character : ");
//		char ch = sc.next().charAt(0);
//		if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'|| ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
//			System.out.println("Character is vowel");
//		}else {
//			System.out.println("Character is consonant");
//		}
//		

// 13. Free Delivery:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter order amount : ");
//		int amount = sc.nextInt();
//		if(amount>=500){
//			System.out.println("Free delivery");
//		}else {
//			System.out.println("Delivery Charges Applicable");
//		}

// 14. Number Comparison:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter number1 : ");
//		int num1 = sc.nextInt();
//		System.out.println("Enter number2 : ");
//		int num2 = sc.nextInt();
//		if(num1==num2){
//			System.out.println("both numbers are equal");
//		}else {
//			System.out.println("both numbers are different");
//		}

// 15. Exam Eligibility:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter % of attendance : ");
//		int attendance = sc.nextInt();
//		if(attendance>=75){
//			System.out.println("Eligible for Exam");
//		}else {
//			System.out.println("Not Eligible");
//		}

// 16. Product Availability:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter product quantity : ");
//		int quantity = sc.nextInt();
//		if(quantity>0){
//			System.out.println("Product Available");
//		}else {
//			System.out.println("Product Out of Stock");
//		}

// 17. Employee Bonus:	
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Salary : ");
//		int salary = sc.nextInt();
//		if(salary>=30000){
//			System.out.println("Eligible for Bonus");
//		}else {
//			System.out.println("Not Eligible for Bonus");
//		}

// 18. Divisible by 3:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Number : ");
//		int num = sc.nextInt();
//		if(num%3==0){
//			System.out.println("Number is divisible by 3");
//		}else {
//			System.out.println("number is not divisible by 3");
//		}

// 19.Temperature Checking: 
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Temprature : ");
//		int temp = sc.nextInt();
//		if(temp>35){
//			System.out.println("Hot day");
//		}else {
//			System.out.println("Normal weather");
//		}

// 20. Job Eligibility:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Age : ");
//		int age = sc.nextInt();
//		if(age>=21){
//			System.out.println("Eligible for Job");
//		}else {
//			System.out.println("Not Eligible for Job");
//		}

// 21. Maximum Number
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter number1 : ");
//		int num1 = sc.nextInt();
//		System.out.println("Enter number2 : ");
//		int num2 = sc.nextInt();
//		if(num1>num2){
//			System.out.println(num1 +" is greater than "+ num2);
//		}else if(num1<num2){
//			System.out.println(num2 +" is greater than "+ num1);
//		}else {
//			System.out.println("Both numbers are equal");
//		}

// 22. Electricity Bill:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter electricity units : ");
//		int unit = sc.nextInt();
//		if(unit>=100){
//			System.out.println("High Electricity Consumption");
//		}else {
//			System.out.println("normal Electricity Consumption");
//		}

// 23. Student Scholarship: 
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter marks : ");
//		int marks = sc.nextInt();
//		if(marks>=80){
//			System.out.println("Eligible for Scholarship");
//		}else {
//			System.out.println("Not Eligible for Scholarship");
//		}

// 24. Password Length:
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter password : ");
//		String password = sc.nextLine();
//		if(password.length()>=8){
//			System.out.println("Strong Password Length");
//		}else {
//			System.out.println("Password Too Short");
//		}

// 25. Number Checking:
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number : ");
		int num = sc.nextInt();
		if (num == 0) {
			System.out.println("Number is Zero");
		} else {
			System.out.println("Number is Non zero");
		}
	}

}
