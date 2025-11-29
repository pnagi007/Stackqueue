package Task;
import java.util.*;
public class Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner scan=new Scanner(System.in);
int[][] a=new int[2][2];
int[][] b=new int[2][2];

int[][] result=new int[2][2];
int[][] result1=new int[2][2];
int[][] result2=new int[2][2];
int[][] result3=new int[2][2];
for(int i=0;i<2;i++)
{
	for(int j=0;j<2;j++)
	{
		a[i][j]=scan.nextInt();
		
	}
}
for(int i=0;i<2;i++)
{
	for(int j=0;j<2;j++)
	{
		b[i][j]=scan.nextInt();
		
	}
}
for(int i=0;i<2;i++)
{
	for(int j=0;j<2;j++)
	{
		result[i][j]=0;
		result1[i][j]=0;
		for(int k=0;k<2;k++)
		{
			result[i][j]+=a[i][k]*a[j][k];
			result1[i][j]+=b[i][k]*b[j][k];
		}
		
	}
}
for(int i=0;i<2;i++)
{
	for(int j=0;j<2;j++)
	{
		result2[i][j]=0;
		for(int k=0;k<2;k++)
		{
			result2[i][j] += 2*a[i][k]*b[j][k];
			
		}
		
	} 
}


for(int i=0;i<2;i++)
{
	for(int j=0;j<2;j++)
	{
		result3[i][j] += result[i][j]+result1[i][j]+result2[i][j];
		System.out.print(result3[i][j] + " ");
	}
}


	}

}
