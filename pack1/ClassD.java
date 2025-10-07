package com.pack1;

public class ClassD {
	void msg()
	{
		System.out.println("Java is Awesome");
	}
	void greeting()
	{
		System.out.println("Good Morning");
	}
	public static void main(String[] args)
	{
		ClassD aobj=new ClassD();
		aobj.msg();
		aobj.greeting();
		System.out.println("_________");
		new ClassD().msg();
		new ClassD().greeting();
	}
}
