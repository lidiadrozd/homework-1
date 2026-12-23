/*
 * демонстрация задания 3
 * массив фигур, полиморфный вызов area()
 */

public class Main3 {
    public static void main(String[] args) {
        Shape s = new Circle("красный", 3);
        System.out.println(s + " площадь=" + s.area());

        Shape[] shapes = {
                new Circle("красный", 3),
                new Circle("синий", 5),
                new Rectangle("зелёный", 4, 6)
        };

        for (Shape sh : shapes) {
            System.out.println(sh + " площадь=" + sh.area());
        }

        System.out.println("shapes[0].equals(shapes[1]): " + shapes[0].equals(shapes[1]));
        System.out.println("hashCode: " + shapes[0].hashCode());
    }
}