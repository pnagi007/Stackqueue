package Task;
import java.util.*;
public class Total_Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the limit:");
		int n=scan.nextInt();
		int[] a=new int[n];
		int count=0;
		int p=0;
		int n1=0;
	
		for(	int i=0;i<n;i++)
		{
			a[i]=scan.nextInt();
		}
		for(int g:a)
		{
			if(g>0)
			{
				p++;
			}
			else if(g<0)
			{
				n1++;
			}
			else
			{
				count++;
			}
		}
		System.out.println("Positive:" +p);
		System.out.println("Negative:" +n1);
		System.out.println("Zeroes:" +count);
		
		
			
		
	}

}
