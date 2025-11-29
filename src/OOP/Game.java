package OOP;
import java.util.*;
public class Game {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Cricket c=new Cricket();
       Football f=new Football();
       c.start();
       c.end();
       c.play();
       f.start();
       f.end();
       f.play();
	}

}
abstract class Game1
{
	abstract public void start();
	abstract public void play();
	abstract public void end();
	void playGame()
	{
		start();
		play();
		end();
	}
}
class Cricket extends Game1
{
	public void start()
	{
		System.out.println("Started");
	}

	public void play() {
		
		System.out.println("Played");
	}
	public void end() {
		
		System.out.println("Overed");
	}
}
class Football extends Game1
{
	public void start()
	{
		System.out.println("Started");
	}

	public void play() {
		
		System.out.println("Played");
	}
	public void end() {
		
		System.out.println("Overed");
	}
}


