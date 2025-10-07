package com.pack1;

public class ClassT
{
	int meth1(int x)
	{
		System.out.println("meth1() called"); 
		return 100/x;
	}
	
	public static void main(String[] args)
	{
		ClassT aobj=new ClassT(); 
		int i=aobj.meth1(10);
		System.out.println("===>"+(i*2));
	}
}
