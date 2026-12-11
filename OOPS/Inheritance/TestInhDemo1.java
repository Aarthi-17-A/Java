//---------------------
//object class methods
//---------------------


package com.oops.inheritance;

public class TestInhDemo1 implements Cloneable{
	
//---------------------------------------------------------------------------------------
	// finalize() --> method called by garbage collector on an object when it has no reference to it ,
//	it is moved to gc and finalize method called
    @Override
    protected void finalize() throws Throwable {
    	System.out.println("finalize method called");
    }
//--------------------------------------------------------------------------------------  
    
// -------------------------------------------------------------------------------------
    int id;
    String name;
//    toString() --> returns the String representation of the object
    @Override
    	public String toString() {
    		
    		return "info ----> ID : " + id + " and " + "Name : " + name;
    	}
    
//--------------------------------------------------------------------------------------
    
	public static void main(String[] args) throws CloneNotSupportedException {
		
		
//	--------------------------------------------------------------------------------------	
		//clone() --> clone copies or creates object from an existing object , and when cloneable is not implemented 
		// it throws CloneNotSupportedException  , so we must implement Cloneable --> this tells java that we can copy this class objects
		//clone() returns object
		TestInhDemo1 t1 = new TestInhDemo1();
		TestInhDemo1 t2 = (TestInhDemo1) t1.clone();		

		System.out.println(t1);
		System.out.println(t2);
//-------------------------------------------------------------------------------------------
		
		
//--------------------------------------------------------------------------------------------		
		//equals(obj) --> method checks whether one object is equals to another object and it returns boolean type (true/false)
		System.out.println(t1.equals(t2)); //false
		
		TestInhDemo1 t3 = new TestInhDemo1();
		TestInhDemo1 t4 = new TestInhDemo1();
		t4 = t3;  //resigning the object
		System.out.println(t3.equals(t4)); //true
		
		System.gc();
//--------------------------------------------------------------------------------------------
		
	
//--------------------------------------------------------------------------------------------
		//hashCode() --> returns the hashcode value of object
		System.out.println(t1.hashCode());
		System.out.println(t2.hashCode());
	
		//another way of getting hashcode values by address of the object
		System.out.println(t1);
		System.out.println(t2);
		int a = 0x1dbd16a6;
		int b = 0x7ad041f3;
		System.out.println(a);
		System.out.println(b);
//----------------------------------------------------------------------------------------------
		

//----------------------------------------------------------------------------------------------
//		getClass() --> returns the runtime class of the object , 
//		returns fully qualified classMName  -->  class com.oops.inherutance.TestInhDemo1 
		System.out.println(t1.getClass());
//----------------------------------------------------------------------------------------------
	}

}