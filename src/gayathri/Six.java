package gayathri;
import java.util.*;
public class Six {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner scan=new Scanner(System.in);
      int n=scan.nextInt();
      int start=1;
      for(int i=0;i<n;i++)
      {
    	  int value=start;
    	  int diff=n-i;
    	  for(int j=0;j<=i;j++)
    	  {
    		  if(i==0 || j==0)
    		  {
    			  System.out.print(value+" ");
    		  }
    		  else
    		  {
    			  value-=diff;
    			  System.out.print(value+" ");
    			  diff++;
    		  }
    	  }
    	  start+=n-i;
    	  System.out.println();
      }
	}

}
