package com.task;

import java.util.Scanner;

public class IsAutomorphicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int temp=num;
		
		int square = num * num;
		boolean isAutomorphic = true;
		
		while(temp > 0) {
			
			if(temp%10 != square % 10) {
				isAutomorphic = false;
				break;
			}
			temp=temp/10;
			square=square/10;
				
		}
		
				
		if(isAutomorphic) {
			System.out.println(num + "is automorphic number");
		}else {
			System.out.println(num + " is not automorphic");
		}

	}

}
