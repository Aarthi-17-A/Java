package com.task;

public class FrequencyCount {

	public static void main(String[] args) {
		int[] arr = {1,2,2,3,1,2};
		int count1 = 0;
		int count2 = 0;
		int count3 = 0;
		
		//using for each loop
		for(int a:arr) {
			if(a == 1) {
				count1++;
			}else if(a == 2) {
				count2++;
			}else if(a == 3) {
				count3++;
			}
			
		}
		System.out.println("1" +"->"+count1);
		System.out.println("2" +"->"+count2);
		System.out.println("3" +"->"+count3);
		
		//using for loop
//		for(int i=0;i<arr.length;i++) {
//			if(arr[i] == 1) {
//				count1++;
//			}else if(arr[i] == 2) {
//				count2++;
//			}else if(arr[i] == 3) {
//				count3++;
//			}
//		}
//		
//		System.out.println("1" +"->"+count1);
//		System.out.println("2" +"->"+count2);
//		System.out.println("3" +"->"+count3);
		
	}

}
