package com.pack1;

public class ClassM
{
	int meth1()
	{
		System.out.println("Hi");
		return 10;
	}
	int meth2()
	{
		System.out.println("hello");
		return new ClassM(). meth1 ()+90;
	}
	public static void main(String[] args)
	{
		System.out.println(new ClassM().meth2());
	}

}
