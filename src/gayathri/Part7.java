package gayathri;

public class Part7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int start=1;
		for(int i=0;i<5;i++)
		{
			for(int j=5;j>i;j++)
			{
				System.out.print(" ");
			}
			for(int j=0;j<=i;j++)
			{
				System.out.print(start+ "");
				start++;
			}
			
			System.out.println("");
		}
	}

}
