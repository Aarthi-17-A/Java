package com.arrays;

public class TwoDJoggedArray {

	public static void main(String[] args) {
		int[][] arr = { {1,2,3} , {4,5,6} , {7,8,9} , {10} };
		
		//using for each loop
//		for(int[] a1:arr) {
//			for(int a:a1) {
//				System.out.print(a + " ");
//			}
//			System.out.println();
//		}
		
		//using for loop
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
		
	}

}
