package Task;
import java.util.*;
public class Online_Banking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		Account account=new Account();
		int choice;
		do
		{
			System.out.println("Display:");
			System.out.println("1.Check balance:");
			System.out.println("2.Deposit:");
			System.out.println("3.Withdraw:");
			System.out.println("4.Exit:");
			System.out.println("Enter your choice:");
			choice=scan.nextInt();
			switch(choice)
			{
			case 1:
				System.out.println("Balance:" + account.balance());
				break;
			case 2:
				System.out.println("Enter the amount:");
				double d=scan.nextDouble();
				account.deposit(d);
				break;
			case 3:
				System.out.println("Enter the amount:");
				double w=scan.nextDouble();
				account.withdraw(w);
				break;
			case 4:
				System.out.println("Thank you...");
				break;
			default:
				System.out.println("Invalid choice.");
			}
		}while(choice!=4);
	}

}
class Account
{
	private String n;
	private String pin;
	private double balance;
	public Account()
	{
		this.n=n;
		this.pin=pin;
		this.balance=balance;
	}
	public String accountNumber()
	{
		return n;
	}
	public String accountPin()
	{
		return pin;
	}
	public double balance()
	{
		return balance;
	}
	public void deposit(double d)
	{
		if(d>0)
		{
			System.out.println("Amount deposited successfully...");
		}
		else
		{
			System.out.println("Invalid");
		}
	}
	public void withdraw(double w)
	{
		if(w>0 && w<=balance)
		{
			System.out.println("Amount withdrawed successfully...");
		}
		else
		{
			System.out.println("Invalid");
		}
	}
}

