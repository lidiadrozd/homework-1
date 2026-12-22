/*
 * Задание 3: базовый класс Shape (фигура)
 * поле: color
 * метод area() переопределяется в наследниках
 * + toString, equals, hashCode
 */

public class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() { return color; }
    public double area() { return 0; }  // базовый, переопределяется

    @Override
    public String toString() { return "Shape{color=" + color + "}"; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Shape)) return false;
        return color.equals(((Shape) o).color);
    }

    @Override
    public int hashCode() { return color.hashCode(); }
}