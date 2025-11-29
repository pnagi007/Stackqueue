package OOP;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class FormValidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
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
