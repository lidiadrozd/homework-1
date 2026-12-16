package pr2;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double a = s.nextDouble();
        int n = s.nextInt();
        double sum = 0, p = 1;
        for (int i = 0; i < n; i++) sum += (p *= a);
        System.out.println(sum);
    }
}