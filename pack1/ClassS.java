package com.pack1;

public class ClassS
{
	int meth1()
	{
		System.out.println("meth1() called");
		return 100;
	}
	public static void main(String[] args)
	{
		ClassS aobj=new ClassS();
		aobj.meth1();
		System.out.println(aobj.meth1());
		System.out.println("aobj.meth1()");
		System.out.println(aobj.meth1()/2);
		System.out.println(aobj.meth1 ()+100);
		System.out.println(aobj.meth1()+aobj.meth1());
	}
}
