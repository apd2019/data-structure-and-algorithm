package coreDataStructures_deepLearning;

public class MoveZerosToEnd {
	//[0,1,0,3,12]
	//sort => [0, 0, 1, 3, 12]
	//shift => [1,3,12,0,0]
	//[1,3,12,0,0]
	
	//use one pointer for placing non - zero elements
	
	public static  void moveZeros(int[] arr) {
		
		int index =0;
		
		for(int i = 0;i<arr.length;i++) {
			if(arr[i] != 0) {
				arr[index] = arr[i];
				index++;
			}
		}
		
		while(index < arr.length) {
			arr[index] = 0;
			index++;
		}
		
		
	}
	
	//helper function to print array
	public static void printArray(int[] arr) {
		for(int i=0; i<arr.length;i++) {
			System.out.println(arr[i] + " ");
		}
	}
	
	public static void main(String[] args) {
		int[] arr = {0, 1, 0, 3, 12};
		
		System.out.println("Original array- ");
		printArray(arr);
		
		moveZeros(arr);
		
		//calling the method
		System.out.println("After moving zeros- ");
		printArray(arr);
	}
	
}
