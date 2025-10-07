package com.pack2;
import java.util.Scanner;


public class Bank 
{
	int pin,balance,accno;
	String name;
	int balance1=0;
	static Scanner sc=new Scanner(System.in);
	
	void banking()
	{
	System.out.println("Welcome to Console Bank");
	System.out.println("Enter Account Number");
	accno=Integer.parseInt(sc.nextLine());
	System.out.println("Enter your Pin");
	 pin=Integer.parseInt(sc.nextLine());
	System.out.println("Enter Account Holder Name");
	 name=sc.nextLine();
	System.out.println("Enter Current Balance");
	 balance=Integer.parseInt(sc.nextLine());
	 this.banking1();
	 
	}
		
		
		void banking1() {
			
			
			System.out.println("\n-----MENU-----");
			System.out.println("1.Deposit");
			System.out.println("2.Withdraw");
			System.out.println("3.Check Balance");
			System.out.println("4.Display Account Details");
			System.out.println("5.Exit");
			
			System.out.println("\nEnter your Choice");
			int choice=Integer.parseInt(sc.nextLine());
			
			switch(choice)
			{
			case 1:
			{
				System.out.println("Enter Amount to Deposit");
				int amount=Integer.parseInt(sc.nextLine());
				System.out.println("Enter your pin");
				int pin1=Integer.parseInt(sc.nextLine());
				if(pin==pin1)
				{
					balance1=balance+amount;
					System.out.println(amount+" has been Deposited Successfully");
				}
				else
				{
					System.out.println("Invalid credentials!!!");
					this.banking1();
					
				}
				this.banking1();
			}
			break;
			case 2:
			{
				System.out.println("Enter Amount to Widthdraw");
				int amount=Integer.parseInt(sc.nextLine());
				System.out.println("Enter Your Pin");
				int pin1=Integer.parseInt(sc.nextLine());
				if(amount<=balance1&& pin==pin1)
				{
					balance1=balance+amount;
					System.out.println(amount+" has been Withdrawed Successfully");
					
				}
				else
				{
					System.out.println("Invalid Credentials!!!");
					this.banking1();
				}
				this.banking1();
			}
			break;
			case 3:
			{
				System.out.println("\nYour Current Balance:"+balance1);
				this.banking1();
			}
			break;
			case 4:
			{
				System.out.println("\nAccount details");
				System.out.println("Account Number:"+accno);
				System.out.println("Bank Holder Name:"+name);
				System.out.println("Account Balance:"+balance1);
				this.banking1();
			}break;
			
			case 5:
			{
				System.out.println("\nThank you for choosing Console Bank");
				System.out.println("Visit Again!!!!");
			}
			break;
			default:
			{
				System.out.println("\nEnter valid number from 1-5 only");
			}
			}
		}
			
		
		public static void main(String[] args) 
		{
			new Bank().banking();
		}
	
}
