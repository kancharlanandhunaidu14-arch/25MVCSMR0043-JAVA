package Assignments;


class Shape {
    double area() {
        return 0;
    }

    @Override
    public String toString() {
        return "This is a Shape";
    }
}

class Circle extends Shape {
    double radius;

    Circle(double r) {
        radius = r;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle with radius: " + radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double l, double w) {
        length = l;
        width = w;
    }

    @Override
    double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle with length: " + length + " and width: " + width;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle with base: " + base + " and height: " + height;
    }
}

public class Assignment4 {
    public static void main(String[] args) {

        Shape[] shapes = new Shape[3];

        shapes[0] = new Circle(5);
        shapes[1] = new Rectangle(10, 5);
        shapes[2] = new Triangle(8, 6);

        for (Shape s : shapes) {
            System.out.println(s.toString());
            System.out.println("Area: " + s.area());
            System.out.println("----------------------");
        }
    }
}
