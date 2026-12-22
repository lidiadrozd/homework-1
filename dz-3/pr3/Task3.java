/*
 * Задание 3: Сформировать B: B_k = A_k mod 10 если A_k > 10,
 * иначе B_k = A_k + 9. Реализовать отдельным статическим методом.
 */
package pr3;
import java.util.Scanner;

public class Task3 {
    // отдельный метод для создания массива B
    static int[] makeB(int[] a) {
        int[] b = new int[a.length];
        for(int i = 0; i < a.length; i++) {
            if(a[i] > 10) b[i] = a[i] % 10;
            else b[i] = a[i] + 9;
        }
        return b;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++) a[i] = s.nextInt();

        int[] b = makeB(a); // вызываем метод
        for(int x : b) System.out.print(x + " "); // выводим через пробел
    }
}