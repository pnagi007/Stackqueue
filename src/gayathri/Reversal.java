package gayathri;

public class Reversal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int start=5;
		for(int i=0;i<5;i++)
		{
			int value=start;
			for(int j=0;j<=i;j++)
			{
				System.out.print(value+ " ");
			}
			--start;
			System.out.println(" ");
		}

	}

}
