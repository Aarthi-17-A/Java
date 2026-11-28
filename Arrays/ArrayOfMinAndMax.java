package com.arrays;

public class ArrayOfMinAndMax {

	public static void main(String[] args) {
		int[] arr = {5,8,2,1,6,3,9,4,7};

		int min = arr[0];
		int max = arr[0];
		
		//using for each loop
//		for(int a:arr) {
//			if(a < min) {
//				min = a;
//			}else if(a > max){
//				max = a;
//			}
//		}
		
		
		//using for loop
		for(int i=0;i<arr.length;i++) {
			if(arr[i] < min) {
				min = arr[i];
			}else if(arr[i] > max){
				max = arr[i];
			}
		}
		
		System.out.println("minimum value of an Array is:" + min);
		System.out.println("maximum value of an Array is:" + max);
		
	}

}
