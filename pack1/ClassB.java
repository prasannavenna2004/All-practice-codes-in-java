package com.pack1;

public class ClassB 
{
	void meth1()
	{
		System.out.println("Hi");
		int i =90;
		System.out.println("i value:"+i);
		System.out.println(10+i);
		System.out.println("10"+i);
	}
	public static void main(String[] args)
	{
		System.out.println("Start");
		System.out.println("Java is awesome");
		ClassB aobj= new ClassB();
		aobj.meth1();
		System.out.println("End");
	}
}