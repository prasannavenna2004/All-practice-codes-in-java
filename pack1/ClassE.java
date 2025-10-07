package com.pack1;

public class ClassE 
{
	void meth1()
	{
		int x=10;
		int y=90;
		System.out.println("x");
		System.out.println('x');
		System.out.println(x);
		System.out.println("x value:"+x);
		System.out.println("y value:"+y);
		System.out.println(x+y);
		System.out.println("===>"+x+y);
		System.out.println("===>"+(x+y));
	}
	public static void main(String[] args) 
	{
		new ClassE().meth1();
	}

}
