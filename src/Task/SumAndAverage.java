package Task;
import java.util.Scanner;

public class SumAndAverage {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int size = scan.nextInt();

        int[] numbers = new int[size];
        int sum = 0;
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scan.nextInt();
            sum += numbers[i];
        }
        double average = (double) sum /size;
        System.out.println(sum);
        System.out.println(average);
        
    }
}