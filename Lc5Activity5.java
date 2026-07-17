package Package1;
import java.util.*;
public class Lc5Activity5 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter size of first array: ");
	        int n = sc.nextInt();
	        int[] arr1 = new int[n];

	        System.out.println("Enter elements of first array:");
	        for (int i = 0; i < n; i++) {
	            arr1[i] = sc.nextInt();
	        }
	        System.out.print("Enter size of second array: ");
	        int m = sc.nextInt();
	        int[] arr2 = new int[m];
	        System.out.println("Enter elements of second array:");
	        for (int i = 0; i < m; i++) {
	            arr2[i] = sc.nextInt();
	        }

	        Arrays.sort(arr1);
	        Arrays.sort(arr2);
	        int[] merged = new int[n + m];
	        int i = n - 1; 
	        int j = m - 1; 
	        int k = 0;

	        while (i >= 0 && j >= 0) {
	            if (arr1[i] >= arr2[j]) {
	                merged[k++] = arr1[i--];
	            } else {
	                merged[k++] = arr2[j--];
	            }
	        }

	        while (i >= 0) {
	            merged[k++] = arr1[i--];
	        }

	        while (j >= 0) {
	            merged[k++] = arr2[j--];
	        }

	        System.out.println("Merged array in descending order:");

	        for (int num : merged) {
	            System.out.print(num + " ");

	        }
	}
}


