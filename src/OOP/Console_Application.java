package OOP;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class Console_Application {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Login l=new Login();
		l.register();
		ATM a=new ATM();
		a.display();
		a.store();
	}

}
class Login
{
	public void register()
	{
	Scanner scan=new Scanner(System.in);
	System.out.println("Enter username:");
	String s=scan.next();
	String pat="^[a-zA-Z0-9][a-zA-Z0-9_-]{2,15}$";
	
	Pattern p=Pattern.compile(pat);
	Matcher m=p.matcher(s);
	if(m.matches()){
		System.out.println("Correct");
	}
	else
	{
		System.out.println("Incorrect");
	}
	
	System.out.println("Enter emailid:");
	String n=scan.next();  //string will have garbage collection if it is called 
	String pat1="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
	Pattern p1=Pattern.compile(pat1);
	Matcher m1=p1.matcher(n);
	if(m1.matches()){
		System.out.println("Correct");
	}
	else
	{
		System.out.println("Incorrect");
	}
	
	System.out.println("Enter password:");
	String a=scan.next();
	String pat2="^(?=.*?[A-Z])(?=.*?[a-z])(?=.*?[0-9])(?=.*?[#?!@$%^&*-]).{8,}$";
	Pattern p2=Pattern.compile(pat2);
	Matcher m2=p2.matcher(a);
	if(m2.matches()){
		System.out.println("Correct");
	}
	else
	{
		System.out.println("Incorrect");
	}
	}
}
class ATM
{
	Scanner scan=new Scanner(System.in);
	private static  double balance=0;
	public void display()
	{
		
	}
	public void store()
	{
		int n;
		do
		{
		System.out.println("Enter the passcode:");
		int a=scan.nextInt();
		System.out.println("Display Menu:");
		System.out.print("1.Deposit" + "\n" + "2.Withdraw" + "\n" + "3.Bank Balance" + "\n" + "4.Exit" + "\n");
		 n=scan.nextInt();
		switch(n)
		{
		case 1:
			deposit(scan);
			break;
		case 2:
			withdraw(scan);
			break;
		case 3:
			balance();
			break;
		case 4:
			System.out.println("Exit....");
			break;
		default:
			System.out.println("Invalid...");
		}}while(n!=4);
			scan.close();
	}
	private static void deposit(Scanner scan)
	{
		System.out.println("Enter the deposit amount:");
		double w=scan.nextDouble();
		if(w>0)
		{
			balance+=w;
			System.out.println("Rs." + w + " deposited successfully");
		}
		else
		{
			System.out.println("Invalid amount");
		}
	}
	private static void withdraw(Scanner scan)
	{
		System.out.println("Enter the withdraw amount:");
		double r=scan.nextDouble();
		if(r>0 && r<=1000)
		{
			balance-=r;
			System.out.println("Rs." + r + " withdrawed successfully");
		}
		else
		{
			System.out.println("Invalid amount");
		}
	}
	private static void balance()
	{
		System.out.println("Display the bank balance:");
		System.out.println("Rs." + balance);
	}

}
