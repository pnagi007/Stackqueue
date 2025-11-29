package OOP;
import java.util.*;
public class BankInterestRate {

	public static void main(String[] args) {
		
        
        SBI s=new SBI();
        s.getInterestRate(2500,5);
        HDFC h=new HDFC();
        h.getInterestRate(2500,5);
        ICICI i=new ICICI();
        i.getInterestRate(2500,5);
	}

}
interface  Bank
{
	public void getInterestRate(int p,int n);
	
}
class SBI implements Bank
{

	public void getInterestRate(int p,int n) {
		// TODO Auto-generated method stub
		double r=0.25;
		double a=(p*n*r)/100;
		System.out.println(a);
	}
	
}
class HDFC implements Bank
{

	public void getInterestRate(int p,int n) {
		
		
		double r=0.35;
		double a=(p*n*r)/100;
		System.out.println(a);
	}
	
}
class ICICI implements Bank
{

	public void getInterestRate(int p,int n) {
		
		
		double r=0.45;
		double a=(p*n*r)/100;
		System.out.println(a);
		
	}
	
}

