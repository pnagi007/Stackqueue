package pattern;
import java.util.Scanner;
public class Numbers {
	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		for(int i=1;i<=n;i++)
		{
			for(int j=i;j<n;j++)
			{
				System.out.print(" ");
			}
			for(int k=1;k<=2*i-1;k++)
			{
				if(k==1 || i==n || k==2*i-1)
				{
					System.out.print(k+" ");
				}
				else
				{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		}
	
}
		
				