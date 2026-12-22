/*
 * Задание 4: Опишите метод, который получает координаты двух точек
 * на плоскости (x1, y1, x2, y2) и возвращает вычисленное расстояние
 * между ними.
 */
package pr2;
import java.util.Scanner;

public class Task4 {

    // метод-калькулятор расстояния с 4я координатами
    static double dist(double x1, double y1, double x2, double y2) {
        // Считаем разницу по осям
        double dx = x2 - x1;
        double dy = y2 - y1;
        // Формула Пифагора: корень из (dx² + dy²)
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Введите x1 и y1:");
        double x1 = s.nextDouble();
        double y1 = s.nextDouble();

        System.out.println("Введите x2 и y2:");
        double x2 = s.nextDouble();
        double y2 = s.nextDouble();

        // вызываем метод и сохр. ответ
        double result = dist(x1, y1, x2, y2);

        // результат
        System.out.println("Расстояние: " + result);
    }
}