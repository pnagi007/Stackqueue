package Task;

import java.util.Arrays;

public class Quick_Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] a= {12,32,4,1,9};
System.out.println(Arrays.toString(a));
process(a);
System.out.println(Arrays.toString(a));
	}
	static int[] process(int[] a)
	{
		if(a.length==1)
		{
			return a;
		}
		int[] left=Arrays.copyOfRange(a, 0, (a.length/2));
		int[] right=Arrays.copyOfRange(a,(a.length/2),a.length);
		
	}

}
