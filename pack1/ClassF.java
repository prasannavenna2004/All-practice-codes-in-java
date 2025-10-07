package com.pack1;

public class ClassF
{
	void meth1()
	{
		System.out.println("meth1() called");
		ClassF aobj=new ClassF();
		aobj.meth2();
		System.out.println(10);
	}
	void meth2()
	{
		System.out.println("meth2() is called");
		System.out.println(20);
	}
	public static void main(String[] args)
	{
		System.out.println("Start");
		ClassF aobj=new ClassF();
		aobj.meth1();
		System.out.println("End");
		
	}
}
