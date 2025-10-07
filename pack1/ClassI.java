package com.pack1;

public class ClassI
{
	void meth1(int a, char c)
	{
		System.out.println("meth1() called");
		System.out.println("a");
		System.out.println(a+a);
		new ClassI().meth2("Java is Awesome",100/2);
		System.out.println('c');
		System.out.println(c);
	}
	void meth2(String s,int i)
	{
		System.out.println("meth2() called");
		System.out.println(i/2);
		System.out.println(s);
	}
	public static void main(String[] args) 
	{
		new ClassI().meth1(100, 'X');
	}

}
