package Task;
import java.util.*;
public class Bank_Exception {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		Account2 a=new Account2();
		System.out.println("Enter the account number:");
		int account_num=scan.nextInt();
		int num;
		do
		{
			System.out.println("Display:");
			System.out.println("1.Deposit");
			System.out.println("2.Withdraw");
			System.out.println("3.Bank Balance");
			System.out.println("4.Exit");
			num=scan.nextInt();
			switch(num)
			{
			case 1:
				System.out.println("Deposit started..." );
				System.out.println(a.deposit(1000));
				break;
			case 2:
				System.out.println("Withdraw started...");
				System.out.println( a.withdraw(300));
				break;
			case 3:
				System.out.println("Bank Balance: " );
				System.out.println(a.balance());
				break;
			case 4:
				System.out.println("Thank you..!");
				break;
			default:
				System.out.println("Invalid account number.");
			}
		}while(num!=4);
		
	}

}
class Account2
{
    int balance;
	public int deposit(int s)
	{
		try
		{
			s+=balance;
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		return s;
	}
	public int withdraw(int a)
	{
		try
		{
			a-=balance;
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		return a;
	}
	public int balance()
	{
		return balance;
	}
}
