/*
 * Задание 3: Дано целое число N (> 0). С помощью операций
 * целочисленного деления и нахождения остатка определить,
 * есть ли в записи числа N нечётные цифры. Вывести True или False.
 */
package pr2;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();  // читаем число
        boolean f = false;    // флаг

        // разб. число по цифрам
        while (n > 0) {

            int lastDigit = n % 10;  // берём посл. цифру

            if (lastDigit % 2 != 0) {  // проверка на четность или нечетность
                f = true;              // ставим флаг
                break;
            }

            n /= 10;
        }

        System.out.println(f);  // вывод true или false
    }
}