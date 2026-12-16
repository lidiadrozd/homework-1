/*
 * Задание «Инфо»: Доработайте программу из лабораторной работы 1:
 * 1. добавьте главное меню на основе цикла while: выполнить расчёт,
 *    информация о программе, информация о разработчике, выход;
 * 2. при ошибочном вводе предлагайте повторить ввод до получения
 *    корректных данных или команды выхода;
 * 3. выполните декомпозицию программы и реализуйте статические методы
 *    для отдельных частей.
 */
package pr2;
import java.util.Scanner;

public class Main {
    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("1-выполнить расчёт 2-о программе 3-о разработчике 0-выход");
            switch (s.nextLine().trim()) {
                case "1" -> runAllCalculations();
                case "2" -> System.out.println("Калькулятор v2.0");
                case "3" -> System.out.println("Лидия Дроздова, УрФУ, ПИИ");
                case "0" -> { return; }
                default -> System.out.println("Нет такого пункта");
            }
        }
    }

    static void runAllCalculations() {
        // формула
        double x = rd("x (>=0): ");
        while (x < 0) x = rd("x: ");
        System.out.println("y = " + (Math.exp(x*x) + Math.sqrt(x/2)));
        // мин/макс
        double a = rd("a: "), b = rd("b: "), c = rd("c: ");
        System.out.println("min=" + Math.min(a, Math.min(b,c)) + " max=" + Math.max(a, Math.max(b,c)));
        // ИМТ
        double w = rd("вес: "); while (w<=0||w>500) w = rd("вес: ");
        double h = rd("рост: "); while (h<=0||h>250) h = rd("рост: ");
        double bmi = w / Math.pow(h/100, 2);
        System.out.println("ИМТ=" + bmi);
    }

    static double rd(String p) {
        while (true) {
            System.out.print(p);
            try { return Double.parseDouble(s.nextLine().trim()); }
            catch (Exception e) { System.out.println("Не число!"); }
        }
    }
}