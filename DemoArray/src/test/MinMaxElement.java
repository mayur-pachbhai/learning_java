package test;

public class MinMaxElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr [] = {10,33,45,97,11,21};
		int max = Integer.MIN_VALUE;
		
		
//	Maximum Element	
		for(int i=0; i<arr.length-1; i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
		}
		System.out.println("Maximum element is : "+max);
		
		
//	Minimum Element	
		int min = Integer.MAX_VALUE;
		for(int i=0; i<arr.length-1; i++) {
			if(arr[i]<min) {
				min = arr[i];
			}
		}
		System.out.println("Minimum element is : "+min);
		
	}

}
