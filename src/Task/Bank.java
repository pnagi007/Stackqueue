package Task;
import java.util.*;
public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		String a="Display..!";
		String b="1.Withdraw";
		String c="2.Deposit";
		String d="3.Bank Balance";
		String e="4.Exit";
	    System.out.println("Enter your account:");
	    String f=scan.nextLine();
	    System.out.println(a + "\n" + b + "\n" + c + "\n" + d + "\n" + e);
	    int n=scan.nextInt();
	    int r=scan.nextInt();
	    switch(n)
	    {
	    case 1:
	    	System.out.println("Withdrawal amount:" + r);
	    	break;
	    case 2:
	    	System.out.println("Deposit amount:");
	    	System.out.println(r);
	    	break;
	    case 3:
	    	System.out.println("Bank balance:");
	    	System.out.println(r);
	    	break;
	    	default:
	    		System.out.println("Thank you visit again");
	    		break;
	    }
	}

}
