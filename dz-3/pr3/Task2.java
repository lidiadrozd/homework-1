/*
 * Задание 2: Найти максимальное количество одинаковых элементов
 * целочисленного массива размера N.
 */
package pr3;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++) a[i] = s.nextInt();

        int max = 0; // тут храним максимум повторов
        for(int i = 0; i < n; i++) {
            int count = 1; // считаем сколько раз встречается a[i]
            for(int j = i + 1; j < n; j++) {
                if(a[i] == a[j]) count++;
            }
            if(count > max) max = count;
        }
        System.out.println(max);
    }
}