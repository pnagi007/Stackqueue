import java.util.*;
public class Task_1 
{
	public static void main(String[] args)
	{
		Scanner o=new Scanner(System.in); 
		System.out.println("Enter String:");
		String a=o.next();
		char []c= {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
		int b=a.length();
		if(b>=8)
		{
			System.out.println("yes");
			if(c!=null)
			{
				System.out.println("uppercase in the String");
			}
		}
	}
}

