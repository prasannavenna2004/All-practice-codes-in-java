package com.pack1;

public class ClassR
{
	public String method1()
	{
		System.out.println(100);
		return new ClassR().method5(new ClassR().method2(10)+
	new ClassR().method4("Java", 2))+" & "+ new ClassR().method3(new ClassR().method6()-5);
	}
	public int method2 (int x)
	{
		System.out.println(200);
		return x * 2 + new ClassR().method7();
	}
	public String method3(int y)
	{
		System.out.println(300);
		return "Result:" + (y + 1);
	}
	public int method4(String s, int times)
	{
		System.out.println(400);
		return 4 * times;
	}
	public String method5(int val)
	{
		System.out.println(500); 
		return "Value=" + (val + 1);
	}
	public int method6()
	{
		System.out.println(600);
		return 50;
	}
	public int method7()
	{
		System.out.println(700);
		return 5;
	}
	public static void main(String[]args)
	{
		ClassR obj = new ClassR();
		System.out.println("Final Output: "+ obj.method1());
	}
}
