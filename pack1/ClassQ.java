package com.pack1;

public class ClassQ
{
	public String testMethod1()
	{
		System.out.println(35);
		return new ClassQ().testMethod3(new ClassQ().testMethod2()) + new ClassQ().testMethod4(" here");
	}
	public int testMethod2()
	{
		System.out.println(25);
		return 25+5;
	}
	public String testMethod3(int a)
	{
		System.out.println(15);
		return "is";
	}
	public String testMethod4(String s)
	{
		System.out.println(45);
		return " awesome";
	}
	public static void main(String[] args)
	{
		ClassQ t = new ClassQ();
		System.out.println("Java "+t.testMethod1());
		}
}

