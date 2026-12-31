package test;

public class Two_D_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int arr [][] = new int [2][3];
//		
//		arr[0][0] = 10;
//		arr[0][1] = 40;
//		arr[0][2] = 50;
//		
//		arr[1][0] = 30;
//		arr[1][1] = 60;
//		arr[1][2] = 80;
//		
//		System.out.println(arr[1][1]);

//	Print element in array	
//		int arr[][] = { { 10, 40, 30 }, 
//						{ 50, 45, 35 }, 
//						{ 15, 80, 70 }, 
//						{ 20, 90, 66 } };
//
//		for (int i = 0; i < 4; i++) {
//			for (int j = 0; j < 3; j++) {
//				System.out.print(arr[i][j] + " ");
//			}
//			System.out.println();
//		}

//	Sum of arr
//		int sum = 0;
//		int arr[][] = { { 10, 40, 30 }, 
//						{ 50, 45, 35 },
//						{ 15, 80, 70 }, 
//						{ 20, 90, 66 } };
//
//		for (int i = 0; i < 4; i++) {
//			for (int j = 0; j < 3; j++) {
//				sum = sum+arr[i][j];
//			}
//		}
//		System.out.println(sum);

//	sum of each row in arr	
//		int arr[][] = { { 10, 40, 30 }, 
//						{ 50, 45, 35 },
//						{ 15, 80, 70 }, 
//						{ 20, 90, 66 } };
//
//		for (int i = 0; i < 4; i++) {
//			int sum = 0;
//			for (int j = 0; j < 3; j++) {
//				sum = sum+arr[i][j];
//			}
//			System.out.println("Sum of "+i+" row : "+sum);
//		}
//		System.out.println();

//	Sum of each column in array
//		int arr[][] = { { 10, 40, 30 }, 
//						{ 50, 45, 35 }, 
//						{ 15, 80, 70 }, 
//						{ 20, 90, 66 } };
//		
//		for (int j = 0; j < 3; j++) {
//			int sum =0; 
//			for (int i = 0; i < 4; i++) {
//				sum+=arr[i][j];
//			}
//			System.out.println("Sum of " + j + " column : " + sum);
//		}
//		System.out.println();

		int arr[][] = { { 10, 40, 30 }, 
						{ 50, 45, 35 }, 
						{ 15, 81, 70 }, 
						{ 20, 90, 67 } };
		System.out.println("Even Numbers ");
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 3; j++) {
				if(arr[i][j]%2==0) {
					System.out.print(arr[i][j]+" ");
				}
			}
		}
		System.out.println();
		
		System.out.println("Odd Numbers ");
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 3; j++) {
				if(arr[i][j]%2!=0) {
					System.out.print(arr[i][j]+" ");
				}
			}
		}
	}

}
