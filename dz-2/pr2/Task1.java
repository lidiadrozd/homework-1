/*
 * Задание 1: Вывести таблицу тангенсов в формате tg(x) = y,
 * где x от 0 до 90 градусов с шагом 5.
 * tg(90) не определено- выводим текст вместо числа.
 */
package pr2;

public class Task1 {
    public static void main(String[] args) {

        for (int x = 0; x <= 90; x += 5) {

            String result; // здесь ответ

            if (x == 90) {
                result = "не определено"; // т.к тангенс 90 не существует
            } else {
                // переводим градусы в радианы и посчитаем tg
                double rad = Math.toRadians(x);
                double tg = Math.tan(rad);
                result = String.format("%.4f", tg);
            }

            // итог
            System.out.println("tg(" + x + "°) = " + result);
        }
    }
}