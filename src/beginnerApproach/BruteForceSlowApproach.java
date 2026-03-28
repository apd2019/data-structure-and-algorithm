package beginnerApproach;

/** example of O(n^2) 
 * using bruteforce approach 
 * slow approach*/

public class BruteForceSlowApproach {
	
	public static int largestBrute(int[] arr) {
		
		int count = 0;
		for(int i = 0;i < arr.length;i++) {
			boolean isLargest = true;
			
			for(int j=0; j<arr.length; j++) {
				
				count++;
				if(arr[j]>arr[i]) {
					isLargest = false;
					break;
				}
				
			}
			
			if(isLargest) {
				System.out.println("Operations- " + count);
				return arr[i];
			}
		}
		System.out.println("Operations- " + count);
		return -1;
	}
	
	public static void main(String[] args) {
		int[] arr= {1, 2, 3, 5,7,9};
		int result = largestBrute(arr);
		System.out.println(result);
	}
}


