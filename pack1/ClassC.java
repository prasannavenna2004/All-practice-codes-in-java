package com.pack1;

public class ClassC 
{
	void meth1()
	{
		System.out.println("Hi from meth1()");
		System.out.println(10);
	}
	public static void main(String[] args)
	{
		System.out.println("Start");
		ClassC aobj=new ClassC();
		aobj.meth1();
		new ClassC().meth1();
		System.out.println("End");
	}
}
