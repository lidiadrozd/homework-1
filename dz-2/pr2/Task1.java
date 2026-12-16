/*
 * Задание 1: Вывести таблицу тангенсов в формате tg(x) = y,
 * где x ∈ [0°; 90°], с шагом 5°. Учесть, что tg(90°) не определено.
 */
package pr2;

public class Task1 {
    public static void main(String[] args) {
        for (int x = 0; x <= 90; x += 5)
            System.out.println("tg(" + x + "°) = " +
                    (x == 90 ? "не определено" : String.format("%.4f", Math.tan(Math.toRadians(x)))));
    }
}