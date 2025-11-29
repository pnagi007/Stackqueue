package OOP;
import java.util.*;
public class GetterSetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner scan=new Scanner(System.in);
String s=scan.next();
int n=scan.nextInt();
int a=scan.nextInt();
Student e=new Student();
e.setter(s);
e.getter();
e.setter1(n);
e.getter1();
e.setter2(a);
e.getter2();
	}

}
class Student
{
	private String name="Naga Gayathri";
	private String name1="";
	private int age=20;
	private int age1=0;
	private int rollno=2324;
	private int rollno1=0;
	public void setter(String p)
	{
		this.name1=p;
		
	}
	public void getter()
	{
		if(name.equals(name1))
		{
			System.out.println("Correct");
		}
		else
		{
			System.out.println("Incorrect");
		}
	}
	public void setter1(int d)
	{
		
		this.age1=d;
		
	}
	public void getter1()
	{
		if(age==age1)
		{
			System.out.println("Correct");
		}
		else
		{
			System.out.println("Incorrect");
		}
	}
	public void setter2(int r)
	{
		
		this.rollno1=r;
	}
	public void getter2()
	{
		if(rollno==rollno1)
		{
			System.out.println("Correct");
		}
		else
		{
			System.out.println("Incorrect");
		}
	}
}