package Task;
import java.util.*;
public class Max_Min {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int m=scan.nextInt();
		int[][] arr=new int[n][m];
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<m;j++)
			{
			arr[i][j]=scan.nextInt();
			}
		}
		int min = arr[0][0];
        int max = arr[0][0];
        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < m; j++) 
            {
                if (arr[i][j] < min)
                {
                    min = arr[i][j];
                }
                if (arr[i][j] > max) 
                {
                    max = arr[i][j];
                }
            }
        }
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
		
	}

}
