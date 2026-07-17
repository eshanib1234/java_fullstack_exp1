package Package1;
import java.util.*;
public class Lc2Activity1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
        if (n == 0) {
            count = 1;
        } 
        else {
        	while(n>0) {
        		n/=10;
        		count++;
        	}
		}
		System.out.println("No of digits:"+count);
		

	}

}
