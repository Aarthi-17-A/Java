package com.arrays;

public class ThreeDArray {

	public static void main(String[] args) {
		int[][][] arr = new int[3][3][3];
		
		// 0th position
		arr[0][0][0] = 1;
		arr[0][0][1] = 2;
		arr[0][0][2] = 3;
		
		arr[0][1][0] = 4;
		arr[0][1][1] = 5;
		arr[0][1][2] = 6;
		
		arr[0][2][0] = 7;
		arr[0][2][1] = 8;
		arr[0][2][2] = 9;
		
		//1st position
		
		arr[1][0][0] = 1;
		arr[1][0][1] = 2;
		arr[1][0][2] = 3;
		
		arr[1][1][0] = 4;
		arr[1][1][1] = 5;
		arr[1][1][2] = 6;
		
		arr[1][2][0] = 7;
		arr[1][2][1] = 8;
		arr[1][2][2] = 9;
		
		//2nd position

		arr[2][0][0] = 1;
		arr[2][0][1] = 2;
		arr[2][0][2] = 3;
		
		arr[2][1][0] = 4;
		arr[2][1][1] = 5;
		arr[2][1][2] = 6;
		
		
		//using for each loop
//		for(int[][] a2:arr) {
//			for(int[] a1:a2) {
//				for(int a:a1) {
//					System.out.print(a + " ");
//				}
//				System.out.println();
//			}
//			System.out.println();
//		}
		
		
		for(int i= 0;i<arr.length;i++) {
			for(int j= 0;j<arr[i].length;j++) {
				for(int k= 0;k<arr[j].length;k++) {
					System.out.print(arr[i][j][k] + " ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}
