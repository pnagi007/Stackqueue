package Task;

import java.util.Arrays;

public class Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] a= {21,12,3,10,1};
int[] b= {21,3,3,10,1};
int[][] x= {{1,2},{3,4}};
int[][] y= {{11,2},{3,4}};
System.out.println(Arrays.deepToString(x));
System.out.println(Arrays.deepEquals(x, y));
System.out.println(Arrays.deepToString(y));
	}

}
