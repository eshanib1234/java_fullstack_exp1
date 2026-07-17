package Package1;
import java.util.*;
public class Lc3Activity4 {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        int[] arr = new int[10];
	        for (int i = 0; i < arr.length; i++) {
	            arr[i] = sc.nextInt();
	        }
	        int start = 0;
	        int end = arr.length - 1;
	        while (start < end) {
	            int temp = arr[start];
	            arr[start] = arr[end];
	            arr[end] = temp;

	            start++;
	            end--;
	        }
	        System.out.println("Reversed Array:");
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i] + " ");
	        }
	}

}
