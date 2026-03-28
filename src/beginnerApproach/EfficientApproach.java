package beginnerApproach;

import java.util.Arrays;

public class EfficientApproach {
	
	public static int largestSort(int arr[]) {
		Arrays.sort(arr);
		return arr[arr.length - 1];
		
		//ex-
		//arr[10]
		//arr[10 - 1]
		//arr[9]
		
//		concept here is-
//		
//		1. sort the array 
//		2. it will sort the array from smallest to largest
//		3. subtract the array size by 1 (arr-1)
//		4. the last number of the array is the largest
//		5. it will return that number as that's largest
		
	}
	
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 5,7,9};
		int result = largestSort(arr);
		System.out.println(result);
	}
}
