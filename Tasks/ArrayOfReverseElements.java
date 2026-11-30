package com.task;

import java.util.Arrays;

public class ArrayOfReverseElements {

	public static void main(String[] args) {
		int[] arr = {23,45,67};
		
		for(int i = 0; i<arr.length; i++) {
			int num = arr[i];
			int rev = 0;
			
			while(num > 0) {
				rev = rev * 10 + (num % 10);
				num = num/10;
			}
		  arr[i] = rev;
	 }
		 System.out.print(Arrays.toString(arr));
		
	}

}
