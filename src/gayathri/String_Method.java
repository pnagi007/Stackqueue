package gayathri;

import java.util.Arrays;



public class String_Method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String a=" 10 20 30 ";
String b="java";
System.out.println(a.toUpperCase());
System.out.println(a.toLowerCase());
System.out.println(a.charAt(0));
System.out.println(a.indexOf('a'));
System.out.println(a.lastIndexOf('a'));
System.out.println(a.equals(b));
System.out.println(a.equalsIgnoreCase(b));
System.out.println(a.concat(b));
System.out.println(b.startsWith("j"));
System.out.println(a.endsWith("a"));

String[] ans=a.trim().split(" ");
int[] arr = new int[ans.length];
for(int i = 0; i < ans.length; i++) {
	arr[i] = Integer.parseInt(ans[i]);
}
for(char c: a.toCharArray())
{
	System.out.print
	(c);
}
System.out.println(Arrays.toString(arr));


	}

}
