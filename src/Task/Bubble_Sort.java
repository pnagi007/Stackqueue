package Task;
import java.util.*;
public class Bubble_Sort {
//Sorting - Bubble sort
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the limit:");
		int n=scan.nextInt();
		int[] ans=new int[n];
		for(int i=0;i<n;i++)
		{
			ans[i]=scan.nextInt();
		}
		
		for(int i=0;i<n-1;i++)
		{
			boolean s=false;
			for(int j=0;j<n-1-i;j++)
			{
				if(ans[j]>ans[j+1]) {
				int swap=ans[j];
				ans[j]=ans[j+1];
				ans[j+1]=swap;	
				}
				s=true;
				printArray(ans);
			}
			if(!s)
			{
			  break;
			}
		}
		System.out.println("Sorted:");
		printArray(ans);
	}

private static void printArray(int[] ans) {
	for()
	
}

}
