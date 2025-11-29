package Task;
import java.util.*;
import java.lang.Math;
public class Threading_Random_Numbers {

	public static void main(String[] args) {
        RandomNumber r = new RandomNumber();
        r.start();
    }

}

class RandomNumber extends Thread {
    static Random random = new Random();

    public void run() {
        try {
            for (int i = 0; i < 10; i++) {
                int num = random.nextInt(100);
                System.out.println("Random number: " + num);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

