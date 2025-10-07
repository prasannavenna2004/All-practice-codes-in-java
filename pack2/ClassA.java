package com.pack2;
import java.util.Arrays;
public class ClassA
{
	String[] meth1(int arr1[],char arr2[])
	{
		int arr3[];
		arr3=new int[arr1.length];
		for(int i=0;i<arr1.length;i++)
		{
			
				arr3[i]=arr1[arr1.length-1-i];
			
		}
		System.out.println("arr1: "+Arrays.toString(arr1));
		System.out.println("arr3: "+Arrays.toString(arr3));
		
	    for (int i = 0; i < arr2.length; i++) 
	    {
            System.out.print(arr2[i] + " ");
        }
	    System.out.println();

        
       
        for (int i = arr2.length - 1; i >= 0; i--)
        {
            System.out.print(arr2[i] + " ");
        }
        System.out.println();
        for (char val : arr2) 
        {
            System.out.print(val + " ");
        }
        System.out.println();
		return new String[] {"java","is","awesome"};
	}
	public static void main(String[] args)
	{
		ClassA obj=new ClassA();
		String[] result=obj.meth1(new int[] {10,20,30,40,50},new char []{'A','B','C','D','E'});
		if (result.length % 2 == 0) 
		{
            System.out.println("Even length array:");
            for (int i = 0; i < result.length / 2; i++)
            {
                System.out.println(result[i]);
            }
        } 
		else 
        {
            System.out.println("Odd length array:");
            for (int i = result.length - 2; i < result.length; i++)
            {
                System.out.println(result[i]);
            }
	}
}
}

