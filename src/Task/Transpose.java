package Task;
import java.util.*;
public class Transpose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner scan=new Scanner(System.in);
int[][] arr=new int[2][2];
for(int i=0;i<2;i++)
{
	for(int j=0;j<2;j++)
	{
		arr[i][j]=scan.nextInt();
	}
}
int[][] result=new int[2][2];

for(int i=0;i<2;i++)
{
	for(int j=0;j<2;j++)
	{
		result[i][j]=arr[j][i];
		System.out.print(result[i][j] + " ");
	}
	System.out.println(" ");
}

	}

}
