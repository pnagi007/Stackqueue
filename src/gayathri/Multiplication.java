package gayathri;
import java.util.Scanner;
public class Multiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		int n=num;
		int ans=0;
		for(int i=1;i<=10;i++)
		{
			ans=n*i;
			System.out.println(n + "*" +i +"="+ans);
		}
		
	}

}
