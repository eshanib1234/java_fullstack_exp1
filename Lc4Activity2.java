package Package1;
import java.util.*;
public class Lc4Activity2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        if (str.matches(".*[aeiouAEIOU].*")) {
            str = str.replaceAll("[aeiouAEIOU]", "z");
            System.out.println(str);
        } else {
            System.out.println("No vowels present");
        }
	}
}
