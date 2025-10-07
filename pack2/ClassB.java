package com.pack2;
public class ClassB
{
	void suggestTravel(int bankBalance, int choice)
	{
		if(bankBalance<1000)
		{
			System.out.println("Sorry!!! You cant travel!! Save more money to start Travelling");
		}
		else
		{
			switch(choice)
			{
			case 1:
				System.out.println("You choose Delhi");
				 int i = 0;
                 while(i < 1) {
                     System.out.println("Exploring Delhi!!");
                     int j = 0;
                     do {
                         System.out.println("Checking monuments in Delhi!!");
                         for(int k = 0; k < 3; k++) {
                             if(k == 0)
                             {
                            	 System.out.println("1.Qutub Minar");
                             }
                             if(k == 1)
                             {
                            	 System.out.println("2.India Gate");
                             }
                             if(k == 2) 
                             {
                            	 System.out.println("3.Taj Mahal");
                             }
                             
                         	}j++;
                   
                     } while(j < 1);
                     i++;
                 }
                
                 break;
			case 2:
			{
				System.out.println("You choose Kerala Can Plan According to your Budget!!");
			}
			break;
			case 3:
			{
				System.out.println("You choose Kedarnath Can Plan According to your Budget!!");
			}
			break;
			case 4:
			{
				System.out.println("You choose Badrinath Can Plan According to your Budget!!");
			}
			break;
                     default:
                     {
                    	 System.out.println("Other Destinations Will be uploaded soon");
                     
                     }
			}
		}
			
		}
	public static void main(String[] args)
	{
		ClassB aobj=new ClassB();
		aobj.suggestTravel(10000,1);
		//aobj.suggestTravel(10000,2);
		//aobj.suggestTravel(100,1);
	}
}
