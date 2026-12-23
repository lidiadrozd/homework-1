/*
 * Задание 3: базовый класс Shape (фигура)
 * поле: color
 * метод area() переопределяется в наследниках
 * + toString, equals, hashCode
 */

import java.util.Objects;

public class Shape {
    private String color;

    public Shape(String color) {
        if (color == null || color.isBlank()) {
            throw new IllegalArgumentException("Укажите цвет");
        }
        this.color = color;
    }

    public String getColor() { return color; }

    public double area() {
        return 0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + color + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Shape shape = (Shape) o;
        return Objects.equals(color, shape.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color);
    }
}