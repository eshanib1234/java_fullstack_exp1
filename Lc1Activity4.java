package Package1;

import java.util.Scanner;

public class Lc1Activity4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a =sc.nextInt();
		if(a%2==0) {
			System.out.println(a + " is even");
		}
		else if(a==0) {
			System.out.println(a + " is zero");
			
		}else {
			System.out.println(a + " is odd");
			
		}
}
}