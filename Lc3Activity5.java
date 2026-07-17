package Package1;
import java.util.*;
public class Lc3Activity5 {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        int[] count = new int[101];
	        for (int i = 0; i < 30; i++) {
	            int mark = sc.nextInt();
	            if (mark >= 0 && mark <= 100) {
	                count[mark]++;
	            }
	        }
	        for (int i = 0; i <= 100; i++) {
	            System.out.println("Mark " + i + " : " + count[i]);
	        }
	}

}
