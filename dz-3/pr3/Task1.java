/*
 * Задание 1: Вывести сначала элементы с чётными номерами,
 * затем с нечётными. Условный оператор не использовать.
 */
package pr3;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++) a[i] = s.nextInt();

        // сначала четные индексы (0, 2, 4...)
        for(int i = 0; i < n; i += 2) System.out.print(a[i] + " ");
        System.out.println();

        // потом нечетные (1, 3, 5...)
        for(int i = 1; i < n; i += 2) System.out.print(a[i] + " ");
    }
}