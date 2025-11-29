package gayathri;
import java.util.*;
public class Part8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int n1=1;
		for(int i=1;i<=2*n;i++)
		{
			for(int j=1;j<=i;j++)
			{
			   System.out.print(" ");
			}
			int h=1;
			for(int j=1;j<2*n-i;j++)
			{
		    	   n1=h;
			   System.out.print(h+" ");
			   h++;	
			}
			
			System.out.println(" ");
		}
	}

}
