/*
 * Circle - наследник Shape
 * доп поле: radius
 * переопределяет area() по формуле π·r²
 */

public class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        if (!Double.isFinite(radius) || radius < 0) {
            throw new IllegalArgumentException("Некорректный радиус");
        }
        this.radius = radius;
    }

    public double getRadius() { return radius; }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle{" + getColor() + ", r=" + radius + "}";
    }
}