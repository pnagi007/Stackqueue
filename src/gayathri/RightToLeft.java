package gayathri;

public class RightToLeft {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int r=4;
int c=4;
int n=1;
for(int i=0;i<r;i++)
{
	if(i%2==0)
	{
		for(int j=0;j<c;j++)
		{
			System.out.print(n+ "  ");
			n++;
		}
	}
	else
	{
		int t=n+c-1;
		for(int j=0;j<c;j++)
		{
			System.out.print(t + "  ");
			t--;
		}
		n+=c;
	}
	System.out.println("");
}
	}

}
