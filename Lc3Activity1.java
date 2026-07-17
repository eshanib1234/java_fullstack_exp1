package Package1;
import java.util.*;
public class Lc3Activity1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[]nums=new int[10];
		for(int i=0;i<10;i++) {
			nums[i]=sc.nextInt();
		}
		int total=0;
		for(int i=0;i<10;i++) {
			total+=nums[i];
		}
		System.out.println("Total:"+total);
	}

}
