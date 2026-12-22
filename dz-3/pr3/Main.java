/*
 * Задание 5: Доработать программу из ЛР2: применить массивы для хранения
 * параметров и передачи данных между статическими методами; выделить методы
 * ввода, вычисления, вывода и проверки; сохранить меню и обработку ошибок.
 */
package pr3;
import java.util.Scanner;

public class Main {
    static Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        while(true) {
            System.out.println("1-расчет 2-о программе 3-о разработчике 0-выход");
            String c = s.nextLine().trim();
            if(c.equals("1")) calc();
            else if(c.equals("2")) System.out.println("ЛР3 с массивами");
            else if(c.equals("3")) System.out.println("Лидия Дроздова, УрФУ, ПИИ");
            else if(c.equals("0")) return;
            else System.out.println("нет такого пункта");
        }
    }

    static void calc() {
//        // 1. формула и параметры в массиве
//        double[] x = readArr(1);
//        double val = x[0];
//        while(val < 0) val = rd("x>=0: ");
//        System.out.println("y=" + (Math.exp(val*val) + Math.sqrt(val/2)));
//
//        // 2. мин макс, три числа в массиве
//        double[] abc = readArr(3);
//        double min = abc[0], max = abc[0];
//        for(double v : abc) {
//            if(v < min) min = v;
//            if(v > max) max = v;
//        }
//        System.out.println("min=" + min + " max=" + max);

        // 3. ИМТ, вес и рост в массиве
        double[] p = readArr(2);
        double w = p[0], h = p[1];
        while(w <= 0 || w > 500) w = rd("вес: ");
        while(h <= 0 || h > 250) h = rd("рост: ");
        System.out.println("ИМТ=" + w / Math.pow(h / 100, 2));
    }

    // метод ввода массива
    static double[] readArr(int n) {
        double[] a = new double[n];
        for(int i = 0; i < n; i++) a[i] = rd("введите число: ");
        return a;
    }

    // ввод одного числа с защитой
    static double rd(String p) {
        while(true) {
            System.out.print(p);
            try { return Double.parseDouble(s.nextLine().trim()); }
            catch(Exception e) { System.out.println("не число"); }
        }
    }
}