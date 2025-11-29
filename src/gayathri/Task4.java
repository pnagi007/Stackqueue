package gayathri;

public class Task4 {
	
	public static void main(String[] args) {
		int num=1;
		for(int i=1;i<=6;i++)
		{
		    int	num2=num;
			for(int j=1;j<=i;j++)
			{
				System.out.print(num2 + " ");
				num2+=2;
			}
			num++;
			System.out.println(" ");
		}
	}
}
