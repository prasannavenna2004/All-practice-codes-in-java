package com.pack1;

public class ClassL
{
	int meth1(int i, String s)
	{
		System.out.println("hi"); 
		System.out.println(s); 
		return 100/i;
	}
	String meth2(int x, int y)
	{
		System.out.println("hello"); 
		System.out.println("x : "+x); 
		System.out.println("y: "+y); 
		return "Java is";
	}
	public static void main(String[] args)
	{
		ClassL aobj=new ClassL();
		System.out.println(aobj.meth2 (0,10)+" awesome");
	}
}