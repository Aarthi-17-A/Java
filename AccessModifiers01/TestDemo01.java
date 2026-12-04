package com.accessmodifiers01;

public class TestDemo01 {

  public TestDemo01(){
	  System.out.println("no-aurg constructor called");
  }
	
	
//	private data members
	private int  id = 101;
	private String name = "aarthi";
	void method1() {
		System.out.println("method 1 called");
	}
	
	
//	default data members
	 int  id1 = 102;
     String name1 = "lisa";
	void method2() {
		System.out.println("method 2 called");
	}
	
//	public data members
	public int  id2 = 103;
    public String name2 = "sneha";
	public void method3() {
		System.out.println("method 3 called");
	}

//	protected data members
	protected int  id3 = 104;
     protected String name3 = "priya";
	  protected  void method4() {
		System.out.println("method 4 called");
	}
	
	
	
	
	public static void main(String[] args) {
		
		TestDemo01 t1 = new TestDemo01();
		
		//private data members are accessible within the class (class scope only)
		System.out.println(t1.id);
		System.out.println(t1.name);
		t1.method1();
		
		
		//default data members are accessible within the class and within the package of same class
		System.out.println(t1.id1);
		System.out.println(t1.name1);
		t1.method2();
		
		//public data members are accessible within the class and within the package and outside of the package
				System.out.println(t1.id2);
				System.out.println(t1.name2);
				t1.method3();
		
				
		//protected data members are accessible within the class and within the package and outside of the package subclass
//				but not directly but by using the subclass object eference variable 
				System.out.println(t1.id3);
				System.out.println(t1.name3);
				t1.method4();
		
	}

}
