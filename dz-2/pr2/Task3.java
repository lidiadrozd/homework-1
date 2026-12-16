package pr2;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        boolean f = false;
        while (n > 0) { if (n % 10 % 2 != 0) { f = true; break; } n /= 10; }
        System.out.println(f);
    }
}