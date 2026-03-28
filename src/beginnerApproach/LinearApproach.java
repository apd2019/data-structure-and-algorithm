package beginnerApproach;

/** example of O(n) 
 * using bruteforce approach 
 * Linear approach */

public class LinearApproach {
	
	public static int largestLinear(int[] arr) {
		
		int count =0;
		int max = arr[0];
		
		for(int i=1; i<arr.length;i++) {
			count++;
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println("Operations- "+ count);
		return max;
	}
	
	public static void main(String[] args) {
		
		int[] arr = {1, 2, 3, 5,7,9};
		int result = largestLinear(arr);
		System.out.println(result);
	}
}


