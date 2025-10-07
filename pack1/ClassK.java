package com.pack1;

public class ClassK
{
	int meth1()
	{
		System.out.println("meth1() called");
		return 99;
	}
	void meth2(int x)
	{
		System.out.println("meth2() called");
		System.out.println("x value:"+x);
	}
	public static void main(String[] args) 
	{
		new ClassK().meth2(new ClassK().meth1()+1);
		
	}

}
