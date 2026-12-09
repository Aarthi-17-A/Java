package com.task;

import java.util.Arrays;

public class FindLeaderElement {

	public static void main(String[] args) {
		int[] arr= {16,17,4,3,5,2};   //output 17 5 2
//		int [] arr = {10,20,30,40,50};    //output 5
//		int [] arr = {50,40,30,20,10};  //50 40 30 20 10
		  
		
//		System.out.println(arr.length);
		int maxFromRight = arr[arr.length-1];
		System.out.println( maxFromRight + " ");

		for(int i=arr.length-2; i >=0; i--) {
			if(arr[i] > maxFromRight) {
				System.out.println(arr[i] + " ");
				 maxFromRight = arr[i];
			}
		}
		
	}

}

