package com.task;

import java.util.Scanner;

public class NthPrimeNumbr {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter input number to get nth prime number");
		int n = sc.nextInt();
		
		int count = 0;
		for(int num=2; num<=50; num++) {
			boolean isprime = true;
			 
			for(int i=2; i<=num/2; i++) {
				if(num % i == 0) {
					isprime = false;
					break;
				}
			}
			
			if(isprime) {
				
				count ++;			
				if(count == n) {
					
				System.out.println(num);
				
				}
			}
			
		}
		

	}

}
