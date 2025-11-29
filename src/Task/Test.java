package Task;
import java.util.*;
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the name");
	
		char[] c=new char[8];
		for(int i=0;i<8;i++)
		{
			c[i]=scan.next().charAt(0);
		}
		     String answer=new String(c);
		     System.out.print(answer);
	
	}

}
