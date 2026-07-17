package Package1;
import java.util.*;
public class Lc3Activity3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int []arr=new int[20];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;
		int max3 = Integer.MIN_VALUE;

		int min1 = Integer.MAX_VALUE;
		int min2 = Integer.MAX_VALUE;
		int min3 = Integer.MAX_VALUE;

		for (int i = 0; i < arr.length; i++) {
		    int x = arr[i];
		    if (x > max1) {
		        max3 = max2;
		        max2 = max1;
		        max1 = x;
		    } else if (x > max2) {
		        max3 = max2;
		        max2 = x;
		    } else if (x > max3) {
		        max3 = x;
		    }

		    if (x < min1) {
		        min3 = min2;
		        min2 = min1;
		        min1 = x;
		    } else if (x < min2) {
		        min3 = min2;
		        min2 = x;
		    } else if (x < min3) {
		        min3 = x;
		    }
		}

		System.out.println("Largest 3: " + max1 + " " + max2 + " " + max3);
		System.out.println("Smallest 3: " + min1 + " " + min2 + " " + min3);
	}

}
