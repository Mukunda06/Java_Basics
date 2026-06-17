class Shape {
    void area() {
        System.out.println("Area of Shape");
    }
}
class Circle extends Shape {
    double radius = 5;
    void area() {
        double a = 3.14 * radius * radius;
        System.out.println("Area of Circle = " + a);
    }
}
class Rectangle extends Shape {
    int length = 10, breadth = 5;
    void area() {
        int a = length * breadth;
        System.out.println("Area of Rectangle = " + a);
    }
}
class Triangle extends Shape {
    int base = 8, height = 4;
    void area() {
        double a = 0.5 * base * height;
        System.out.println("Area of Triangle = " + a);
    }
}
public class ShapeArea {
    public static void main(String[] args) {
        Shape s;
        s = new Circle();
        s.area();
        s = new Rectangle();
        s.area();
        s = new Triangle();
        s.area();
    }
}

