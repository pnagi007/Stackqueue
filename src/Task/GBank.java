package Task;

import java.util.Scanner;

public class GBank {

	private static Object account;

	public static void main(String[] args)
	{
		System.out.println("Enter Amount:");
		Scanner o=new Scanner(System.in);
		double d=o.nextDouble();
		while(true)
		{
			System.out.println("Deposit\nWithdraw\nCheckbalance\nExit");
		}
		int choice=o.nextInt();
		try
		{
			switch(choice)
			{
			case 1:
				System.out.println("Deposit Amount:");
				double d1=o.nextDouble();
				account.deposit(d1);
			case 2:
				System.out.println("Withdraw Amount:");
				double w=o.nextDouble();
				account.withdraw(w);
			case 3:
				System.out.println("balance:");
				account.checkbalance();
			case 4:
				System.out.println("Thank you");
			default:
				System.out.println("Invalid");
			}
		}
		catch(Exception e)
		{
			System.out.println("Error"+e.getMessage());	
		}
		class Bank
		{
			private double balance;
			public Bank(double amount, double balance)
			{
				this.balance=balance;
			}
			public void deposit(double amount)
			{
				if(amount<=0)
				{
					System.out.println("Amount in Positive");
				}
				balance+=amount;
				System.out.println("Deposited amount:"+amount);
			}
			public void withdraw(double amount)throws Exception
			{	
				if(amount<=0)
				{
					System.out.println("Amount in Positive");
				}
				balance+=amount;
				System.out.println("Deposited amount:"+amount);
			}
			public void checkbalance(double amount)throws Exception
			{
				System.out.println("balance Amount:"+amount);
			}
			
			
		
		
		
				
			
					
				
			}
		}
	}

	

}
