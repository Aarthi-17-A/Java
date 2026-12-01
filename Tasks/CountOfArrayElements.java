package com.task;

public class CountOfArrayElements {

	public static void main(String[] args) {
		int[] arr = {23,45,32,223,4};

	 int count = 0;
	 
	 for(int a:arr) {
		while(a > 0) {
		int value =  a%10;
		   if(value == 2) {
			   count++;
		   }
		  a  = a/10;
		}
	 }
	 System.out.println(count);
	 
	}

}
