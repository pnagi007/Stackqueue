package Task;
import java.util.*;
public class Two_Dimensional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//2D dynamic
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the limit:");
		int n=scan.nextInt();
		int[][] a=new int[n][n];
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				a[i][j]=scan.nextInt();
			}
		}
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				//a[i][j]=scan.nextInt();
				System.out.println(a[i][j] + "\t");
			}
			System.out.println();
		}
	}

}
