package gayathri;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=1;
		for(int i=1;i<=6;i++)
		{
			int num2=num;
			for(int j=1;j<=i;j++)
			{
				System.out.print(num2 + " ");
				num2+=2;
			}
			for(int j=0;j<=i;j++)
			{
				System.out.print(" *");
			}
			System.out.println(" ");
		}
	}

}
