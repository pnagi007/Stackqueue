package gayathri;
import java.util.*;
public class Task {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int odd=1;
		int even=2;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=i;j++) {
			if(n%2==0)
			{
				System.out.print(even);
				even+=2;
			}
			else
			{
				System.out.print(odd);
				odd+=2;
			}
			System.out.println();
			}
		}
	}

}
