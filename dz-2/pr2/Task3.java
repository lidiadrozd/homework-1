/*
 * Задание 3: Дано целое число N (> 0). С помощью операций
 * целочисленного деления и нахождения остатка определить,
 * есть ли в записи числа N нечётные цифры. Вывести True или False.
 */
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