package coreDataStructures_deepLearning;

//Array Traversal method
//visit every element
//

public class ArrayTraversal {
	
	public static void traverse(int[] arr) {
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
			
		}
		
	}
	
	public static void main(String[] args) {
		int[] arr = {5, 2, 8, 1};
		traverse(arr);
	}
}
