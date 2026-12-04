package accessmodifiers02;

import com.accessmodifiers01.TestDemo01;

public class TestDemo03 extends  TestDemo01{

	public static void main(String[] args) {
		TestDemo01 t1 = new TestDemo01();
      
		
		//public data members are accessible within the class and within the package and outside of the package
		System.out.println(t1.id2);
		System.out.println(t1.name2);
		t1.method3();
		
		
		//protected data members are accessible within the class and within the package and outside of the package subclass
//		but not directly but by using the subclass object eference variable 
		TestDemo03 t2 = new TestDemo03();
		
		System.out.println(t2.id3);
		System.out.println(t2.name3);
		t2.method4();
		
	}

}
