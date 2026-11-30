package com.task;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter a number");
		int num = sc.nextInt();
		int square = num * num;
		int sum = 0;
		
		while(square > 0) {
		sum  = sum + (square % 10);
			square = square/10;
		}
		
		System.out.println(sum);
		
		if(sum == num) {
			System.out.println(num + " is a neon number");
		}else {
			System.out.println(num + " is not a neon number"); 
		}
		
}
}