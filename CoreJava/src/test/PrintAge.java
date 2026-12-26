package test;

public class PrintAge {

	public static void main(String[] args) {
		//Initialization & Declaration
		/* int age = 23;
		System.out.println("My Age is " + age); */
		
		//Numeric Data types
		byte age = 12;
		short salary = 30000;
		int population  = 5000000;
		long mobileNo = 8046651665l;
		
		System.out.println("Age is - " + age);
		System.out.println("salary is - " + salary);
		System.out.println("population is - " + population);
		System.out.println("mobile number is - "+ mobileNo);
		
		//Fractional data types
		float height  = 5.8f;
		double price = 999.2738;
		System.out.println("height is - " + height + " Foot");
		System.out.println("price is - " + price);
		
		//Character data type 
		char grade = 'A';
		System.out.println("Grade is - " +grade);
		
		// Boolean Data type
		boolean statement = true;
		System.out.println("Given Statement is "+ statement);
		
		//String Data type
		String address = "flat.no 4";
		System.out.println("address is - " +address);
	}

}
