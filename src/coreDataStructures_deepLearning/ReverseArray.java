package coreDataStructures_deepLearning;

import java.util.Arrays;

//Idea- swap from both ends
//[1,2,3,4]
//0th index -> swap 1
//3rd index -> swap 4

public class ReverseArray {
	
	//[1, 2, 3, 4, 5]
	public static int[] reverse(int[] arr) {
		
		int left = 0;
		int right = arr.length - 1;
		
		while(left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			
			left++;
			right--;
			
		}		
		return arr;
	}
	
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5};
		System.out.println(Arrays.toString(reverse(arr)));
		
	}
	
}
