package test;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5};
		int arr1[] = new int[arr.length]; 
		int j = 0;
		for(int i = arr.length-1; i>=0;i--) {
			arr1[j] = arr[i]; 
			j++;
		}
		
		for(int i=0; i<arr.length;i++) {
			System.out.print(" "+arr1[i]);
		}
	}

}
