package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayOfConsoleValues {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter the size of an aaray ");
		int size = sc.nextInt();

		int[] numbers = new  int[size];
		
		System.out.println("enter the  values");
	
		for(int i= 0; i < numbers.length;i++) {
			 numbers[i] = sc.nextInt();
		}
		
		System.out.println(Arrays.toString(numbers));
	}

}
