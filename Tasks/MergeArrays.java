package com.task;

import java.util.Arrays;

public class MergeArrays {

	public static void main(String[] args) {
		int[] a = {10,20,30,40};
		int[] b = {50,60,70,80,90};
		
		int[] c = new int[a.length + b.length];
		
		for(int i =0; i<a.length; i++) {
			c[i] = a[i];
		}
		
		for(int j =0; j<b.length; j++) {
			c[a.length + j] = b[j];
		}
		
		System.out.println(Arrays.toString(c));
	}

}
