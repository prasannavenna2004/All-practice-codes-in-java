package com.pack1;

public class ClassA
{
	public void meth1()
	{
		System.out.println("Hi from meth1()");
		System.out.println(10);
		
	}
	public void meth2()
	{
		System.out.println("Hi from meth2()");
		System.out.println(20);
	}
	public static void main(String[] args)
	{
		System.out.println("Start");
		System.out.println("Java is Awesome");
		ClassA aobj = new ClassA();
		aobj.meth1();
		aobj.meth2();
		System.out.println("End");
	}
}
