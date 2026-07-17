package Package1;
import java.util.*;
public class Lc1Activity2 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int[] marks = new int[3];
	int count = 0;
	for (int i = 0; i < 3; i++) {
	    marks[i] = sc.nextInt();

	    if (marks[i] >= 35) {
	        count++;
	    }
	}
	System.out.println("Passed students: " + count);
}
}
