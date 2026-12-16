/*
 * Задание 4: Опишите метод, который получает координаты двух точек
 * на плоскости (x1, y1, x2, y2) и возвращает вычисленное расстояние
 * между ними.
 */
package pr2;
import java.util.Scanner;

public class Task4 {
    static double dist(double x1, double y1, double x2, double y2) {
        return Math.hypot(x2 - x1, y2 - y1);
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Введите x1 y1 x2 y2 (по одному на строку):");
        System.out.println(dist(s.nextDouble(), s.nextDouble(),
                s.nextDouble(), s.nextDouble()));
    }
}