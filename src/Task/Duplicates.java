package Task;
import java.util.*;
public class Duplicates {
public static void main(String[] args) {
	        Scanner scan = new Scanner(System.in);
	        System.out.print("Enter the size of the array: ");
	        int size = scan.nextInt();

	        int[] arr = new int[size];
	        System.out.println("Enter " + size + " numbers:");
	        for (int i = 0; i < size; i++) {
	            arr[i] = scan.nextInt();
	        }
	        int[] unique = new int[size];
	        int uniqueCount = 0;
	        for (int i = 0; i < size; i++) {
	            boolean isDuplicate = false;
	            for (int j = 0; j < uniqueCount; j++) {
	                if (arr[i] == unique[j]) {
	                    isDuplicate = true;
	                    break;
	                }
	            }
	            if (!isDuplicate) {
	                unique[uniqueCount] = arr[i];
	                uniqueCount++;
	            }
	        }
	        System.out.println("Array after removing duplicates:");
	        for (int i = 0; i < uniqueCount; i++) {
	            System.out.print(unique[i] + " ");
	        }
	    }
	}