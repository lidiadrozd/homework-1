/*
 * Задание 2: Дано вещественное число A и целое число N (> 0).
 * Используя один цикл, найти сумму: A + A² + A³ + ... + Aᴺ.
 */
package pr2;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        double a = s.nextDouble();  // A (число)
        int n = s.nextInt();        // N (кол-во до какой степени считать)

        double sum = 0;  // сумма получившаяся
        double p = 1;    // степень изначальная

        // идём от 0 до N 1 (всего N кругов)
        for (int i = 0; i < n; i++) {
            p = p * a;      // умножаем p на A (получаем следующую степень)
            sum = sum + p;  // добавляем эту степень в копилку
        }

        System.out.println(sum);  // результат
    }
}