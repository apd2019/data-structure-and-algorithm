package beginnerApproach;

public class TimeComparisons {

	public static int slowApproach() {
		
		int count = 0;
		int n = 100;
		//logic
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				count++;
			}
		}

		System.out.println("The operations done in O(n^2)- " + count);
		return count;
	}
	
	public static int slightlyFastApproach() {
		int count = 0;
		int n= 100;
	
		for(int i=0; i<n; i++) {
			count++;
		}
		
		System.out.println("The operations done in O(n)- " + count);
		return count;
	}
	

	public static void main(String[] args) {
		slowApproach();
		slightlyFastApproach();
	}
}
