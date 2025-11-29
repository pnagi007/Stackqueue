package OOP;
import java.util.*;
public class Vehicle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Car c=new Car();
c.fuelType();
c.move();
	}

}
abstract class Vehicle1
{
	abstract public void move();
	void fuelType()
	{
		System.out.println("Diesel");
	}
}
class Car extends Vehicle1
{

	@Override
	public void move() {
		// TODO Auto-generated method stub
		System.out.println("Worked");
	}
	
}