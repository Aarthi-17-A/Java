package com.arrays;


public class ArrayOf3Matrix {

	public static void main(String[] args) {
		String[][] arr = new String[3][3];
		
		arr[0][0] = "aarthi";
		arr[0][1] = "bca";
        arr[0][2] = "java";
        
    	arr[1][0] = "lisa";
		arr[1][1] = "mca";
        arr[1][2] = "python";
        
    	arr[2][0] = "tina";
		arr[2][1] = "btech";
        arr[2][2] = "sql";
        
        
        //using for each loop
//        for(String[] a1:arr) {
//        	for(String a:a1) {
//        		System.out.print(a + " ");
//        	}
//        	System.out.println();
//        }
        
        //using for loop
        for(int i=0; i<arr.length; i++) {
        	for(int j=0; j<arr[i].length; j++) {
        		System.out.print(arr[i][j] + " ");
        	}
        	System.out.println();
        }
       
	}

}
