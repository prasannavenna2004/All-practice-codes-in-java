package com.pack1;

public class ClassO
{
	String meth1(int a, int b)
	{
		System.out.println(10); 
		System.out.println((54+a)-b);
		int value=new ClassO().meth5();
		System.out.println(value); 
		return "Java";
	}
	int meth2(int a)
	{
		System.out.println(75);
		int b=5;
		System.out.println(b-a); 
		return (5*5)-b;
	}
	void meth3()
	{
		System.out.println("Start");
		System.out.println(new ClassO().meth4()); 
		System.out.println(40);
	}
	 String meth4() 
	 {  
		System.out.println("Today is Monday"); 
	    return new ClassO().meth1(4, 8);
	 }

	int meth5()
	{
		ClassO obj=new ClassO();
		System.out.println(99); 
		return obj.meth2(5);
	}
	public static void main(String[]args)
	{
		ClassO aobj=new ClassO();
		aobj.meth3();
    }
}