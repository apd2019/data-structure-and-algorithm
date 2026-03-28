package coreDataStructures_deepLearning;

//Find Max = O(n) 
//keep track of the biggest number seen so far
public class FindMaximumOn {
	
	public static int findMax(int[] arr) {
		
		int max = arr[0];
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i]> max) {
				max = arr[i];
			}
		}
		
		return max;
	}
	
	public static void main(String[] args) {
		int arr[] = {1000,5,6,7,8,9,19,109};
		System.out.println(findMax(arr));
	}
}
