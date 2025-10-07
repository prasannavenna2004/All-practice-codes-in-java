package com.pack2;
import java.util.Scanner;
public class mystery {
static Scanner sc=new Scanner(System.in);
void haunted_house()
{

   
    System.out.println("◤—————————————————————————————————————————◥");
    System.out.println(" 👻 OOOPS!!! You are LOCKED in my Haunted House! 👻");
    System.out.println("◣—————————————————————————————————————————◢\n");

   
    System.out.println("Your mission: Solve puzzles and escape the haunted mansion.");
    System.out.println("But beware! Each move can be tricky and dangerous.\n");

    
    System.out.println("🔹 You start with 100 Health Points.");
    System.out.println("🔹 Every correct move/puzzle solved: +20 Health.");
    System.out.println("🔹 Every wrong move/puzzle attempt: -40 Health.\n");

   
    System.out.println("Instructions:");
    System.out.println("1. Explore rooms and collect items to help you.");
    System.out.println("2. Solve puzzles to unlock doors and progress.");
    System.out.println("3. Beware of traps and enemies.");
    System.out.println("4. Use inventory(backpack) wisely to survive and escape.\n");

    
    System.out.println("Press Enter to Start your Adventure...");
    System.out.println("Enter yor name");
    String user_name=sc.nextLine();
    
    System.out.println("That's Great!!!"+" "+user_name+" "+"Let's Start.");
    
   
   
   new mystery().switch1();
    
    
}
void switch1()
{
System.out.println("Choose one");
System.out.println("1.Go North");
System.out.println("2.Go South");
System.out.println("3.Go West");
System.out.println("4.Go East");
 int hint1=Integer.parseInt(sc.nextLine());
int health = 100;
	switch(hint1)
    {
    case 1:
    {
    	System.out.println("To continue find the output for below code");
    	System.out.println("for(int i = 1; i <= 3; i++) {\r\n"
    			+ "    for(int j = 1; j <= i; j++) {\r\n"
    			+ "        System.out.print(i + \"\" + j + \" \");\r\n"
    			+ "    }\r\n"
    			+ "}");
    	System.out.println("write the output seperate by spaces if needed keep the answer between double quotes");
    	String input1=sc.nextLine();
    	String correct1="11 21 22 31 32 33";
    	if(input1==correct1)
    	{
    		System.out.println("Amazing You are correct!!");
    		System.out.println("Health Score:"+(health=health+20));
    	}
    	else
    	{
    		System.out.println("You are wrong!!!");
    		System.out.println("Health Score:"+(health=health-40));
    	}
    	break;
    
    }
    case 2:
    {
    	System.out.println("To continue find the output for below code");
    	System.out.println("for (int i = 1; i <= 2; i++) {\r\n"
    			+ "    for (int j = 1; j <= 3; j++) {\r\n"
    			+ "        System.out.print(i * j + \" \");\r\n"
    			+ "    }\r\n"
    			+ "}");
		
    	System.out.println("write the output seperate by spaces if needed keep the answer between double quotes");
    	String input2=sc.nextLine();
    	String correct2="1 2 3 2 4 6";
    	if(input2==correct2)
    	{
    		System.out.println("Amazing You are correct!!");
    		System.out.println("Health Score:"+(health=health+20));
    	}
    	else
    	{
    		System.out.println("You are wrong!!!");
    		System.out.println("Health Score:"+(health=health-40));
    	}
    	break;
    	
    	
    }
    case 3:
    {
    	System.out.println("To continue find the output for below code");
    	System.out.println("int count = 0;\r\n"
    			+ "for (int i = 1; ; i++) {\r\n"
    			+ "    if (i % 7 == 0) break;\r\n"
    			+ "    count++;\r\n"
    			+ "}\r\n"
    			+ "System.out.print(count);\r\n"
    			+ "");
    	System.out.println("write the output seperate by spaces if needed");
    	int input3=Integer.parseInt(sc.nextLine());
    	int correct3=6;
    	
    	if(input3==correct3)
    	{
    		System.out.println("Amazing You are correct!!");
    		System.out.println("Health Score:"+(health=health+20));
    	}
    	else
    	{
    		System.out.println("You are wrong!!!");
    		System.out.println("Health Score:"+(health=health-40));
    	}
    	break;
    }
    case 4:
    {
    	System.out.println("To continue find the output for below code");
    	System.out.println("int num = 987;\r\n"
    			+ "int sum = 0;\r\n"
    			+ "while (num > 0) {\r\n"
    			+ "    sum += num % 10;\r\n"
    			+ "    num /= 10;\r\n"
    			+ "}\r\n"
    			+ "System.out.print(sum);\r\n"
    			+ "");
    	System.out.println("write the output seperate by spaces if needed");
    	int input4=Integer.parseInt(sc.nextLine());
    	int correct4=24;
    	
    	if(input4==correct4)
    	{
    		System.out.println("Amazing You are correct!!");
    		System.out.println("Health Score:"+(health=health+20));
    	}
    	else
    	{
    		System.out.println("You are wrong!!!");
    		System.out.println("Health Score:"+(health=health-40));
    	}
    	break;
    }
    default:
    {
    	System.out.println("Enter valid number from 1-4 only");
    	new mystery().switch1();
    }
    }
	System.out.println("Congrats !! you crossed 1st level");
}
public static void main(String[] args) {
	new mystery().haunted_house();
}
}
