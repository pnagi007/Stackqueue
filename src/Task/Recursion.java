package Task;
import java.util.*;
public class Recursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++)
		{
			arr[i]=scan.nextInt();
		}
		
		for(int i=0;i<n;i++)
		{
			
			if(arr[i]%2==0)
			{
				System.out.print(arr[i]);
			}
			System.out.println();
		}
		
		for(int i=0;i<n;i++)
		{
			
			if(arr[i]%2!=0)
			{
				System.out.print(arr[i]);
			}
			System.out.println();
		}
		
	}

}
