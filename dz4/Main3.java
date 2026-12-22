/*
 * демонстрация задания 3
 * массив фигур, полиморфный вызов area()
 */

public class Main3 {
    public static void main(String[] args) {
        Shape s = new Circle("синий", 3);
        System.out.println(s + " -> площадь=" + s.area());

        Shape[] arr = {
                new Circle("синий", 3),
                new Rectangle("зелёный", 4, 6),
                new Circle("красный", 5)
        };

        for (Shape sh : arr) {
            System.out.println(sh + " -> площадь=" + sh.area());
        }

        System.out.println("equals: " + arr[0].equals(arr[2]));
        System.out.println("hashCode: " + arr[0].hashCode());
    }
}