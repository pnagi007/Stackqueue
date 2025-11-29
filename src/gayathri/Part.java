package gayathri;

public class Part {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int start=5;
		for(int i=0;i<5;i++)
		{
			for(int j=5;j>i;j--)
			{
				System.out.print(" ");
			}
			for(int j=0;j<=i;j++)
			{
				int value=start;
				System.out.print(value +"");
				
			}
			--start;
			System.out.println(" ");
		}
	}

}
