package com.accessmodifiers01;

public class TestDemo02 {

	public static void main(String[] args) {
		
		TestDemo01 t1 = new TestDemo01();
		
		//private data members are not accessible outside of the class (class scope only)
//				System.out.println(t1.id);
//				System.out.println(t1.name);
//				t1.method1();
				
				
				//default data members are accessible within the class and within the package of same class
				System.out.println(t1.id1);
				System.out.println(t1.name1);
				t1.method2();
				
				//public data members are accessible within the class and within the package and outside of the package
				System.out.println(t1.id1);
				System.out.println(t1.name1);
				t1.method3();
				
				//protected data members are accessible within the class and within the package and outside of the package subclass
//				but not directly but by using the subclass object eference variable 
				System.out.println(t1.id3);
				System.out.println(t1.name3);
				t1.method4();
	}

}
