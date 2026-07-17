package Package1;
import java.util.*;
public class Lc1Activity3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int [] marks =new int[5];
		for(int i=0;i<5;i++) {
			marks[i]=sc.nextInt();
		}
		int positivecount=0;
		int negativecount=0;
		for(int i=0;i<5;i++) {
			if(marks[i]>0) {
				positivecount++;
			}
			else {
			negativecount++;
			}
		}
		System.out.println("Positive Number:"+positivecount);
		System.out.println("Negative Number:"+negativecount);

	}

}
