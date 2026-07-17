package Package1;
import java.util.*;
public class Lc4Activity5 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String string1 = sc.next();
        String string2 = sc.next();
        String string3 = string1 + new StringBuilder(string2).reverse();
        System.out.println(string3);
	}
}
