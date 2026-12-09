package com.task;

import java.util.Random;

import java.util.Scanner;

public class GuessRandomNumberGame {
   public static void main(String[]args) {
	Random r = new Random();
	int rn = r.nextInt(100)+1;
	
	Scanner sc = new Scanner(System.in);
	System.out.println("guess a number between 1 to 100 , you have 3 chances");
	System.out.println("----------------------------------------------------");
	for(int i=1;i<=3;i++) {
		System.out.println("Chance " + i + " enter your guess");
		System.out.println("----------------------------------------------------");
		int input = sc.nextInt();
		
		if(rn == input) {
			System.out.println("Congratulations you guessed  correctly!");
		}else if(input > rn && i<3) {
			System.out.println("Try again, your guess was slightly High than the Number");
		}else if(input < rn && i<3) {
			System.out.println("Try again, your guess was slightly Low than the Number");
		}else if(i==3 && input != rn) {
			System.out.println("Better Luck next time! the number was " + rn);
		}
	}
	
	}
}
