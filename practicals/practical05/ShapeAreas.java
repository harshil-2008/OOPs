abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    private double radius;
    public Circle(double radius) { this.radius = radius; }
    @Override
    double area() { return Math.PI * radius * radius; }
    @Override
    public String toString() { return "Circle(r=" + radius + ")"; }
}

class Rectangle extends Shape {
    private double length, width;
    public Rectangle(double length, double width) { this.length = length; this.width = width; }
    @Override
    double area() { return length * width; }
    @Override
    public String toString() { return "Rectangle(" + length + "x" + width + ")"; }
}

class Triangle extends Shape {
    private double base, height;
    public Triangle(double base, double height) { this.base = base; this.height = height; }
    @Override
    double area() { return 0.5 * base * height; }
    @Override
    public String toString() { return "Triangle(b=" + base + ", h=" + height + ")"; }
}

public class ShapeAreas {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(3, 8),
            new Circle(7)
        };

        double totalArea = 0;
        Shape largest = shapes[0];

        System.out.println("Polymorphic Shape Area Calculation:");
        for (Shape s : shapes) {
            double a = s.area();
            totalArea += a;
            if (a > largest.area()) {
                largest = s;
            }
            System.out.printf("%-20s Area: %8.2f | Running Total: %8.2f%n", s, a, totalArea);
        }

        System.out.printf("\nTotal Area: %.2f%n", totalArea);
        System.out.printf("Largest Shape: %s with area %.2f%n", largest, largest.area());
    }
}
