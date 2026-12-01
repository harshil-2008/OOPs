abstract class Shape { abstract double area(); }
class Circle extends Shape {
    double r; Circle(double r) { this.r = r; }
    double area() { return Math.PI * r * r; }
}
class Rectangle extends Shape {
    double l, w; Rectangle(double l, double w) { this.l=l; this.w=w; }
    double area() { return l*w; }
}
class Triangle extends Shape {
    double b, h; Triangle(double b, double h) { this.b=b; this.h=h; }
    double area() { return 0.5*b*h; }
}
public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle(2), new Rectangle(4,5), new Triangle(3,6)};
        double total=0, largest=0;
        for (Shape s : shapes) {
            double a=s.area(); total+=a; largest=Math.max(largest,a);
            System.out.println("Area: " + a + ", Running total: " + total);
        }
        System.out.println("Largest: " + largest);
    }
}
