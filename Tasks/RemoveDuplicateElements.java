package com.task;

import java.util.Arrays;

public class RemoveDuplicateElements {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 10, 30, 20 };
		int[] temp = new int[arr.length];
		int tempCount = 0;

		for (int i = 0; i < arr.length; i++) {
			boolean isInTemp = false;
			for (int j = 0; j < tempCount; j++) {
				if (arr[i] == temp[j]) {
					isInTemp = true;
					break;
				}
			}
			if (isInTemp == false) {
				temp[tempCount] = arr[i];
				tempCount++;

			}

		}
			System.out.print(Arrays.toString(Arrays.copyOf(temp,tempCount)));
		
	}

}
