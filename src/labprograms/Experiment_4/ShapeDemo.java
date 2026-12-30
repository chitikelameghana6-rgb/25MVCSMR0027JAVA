package labprograms.Experiment_4;

abstract class Shape {

    // Abstract Method
    abstract double area();

    // toString Method
    public abstract String toString();
}

// Circle Subclass
class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle (Radius: " + radius + ")";
    }
}

// Rectangle Subclass
class Rectangle extends Shape {

    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle (Length: " + length +
                ", Width: " + width + ")";
    }
}

// Triangle Subclass
class Triangle extends Shape {

    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle (Base: " + base +
                ", Height: " + height + ")";
    }
}

// Driver Class
public class ShapeDemo {

    public static void main(String[] args) {

        // Creating an array of Shape objects
        Shape[] shapes = {
                new Circle(5),
                new Rectangle(10, 5),
                new Triangle(8, 6)
        };

        // Runtime Polymorphism
        System.out.println("SHAPE DETAILS");
        System.out.println("========================");

        for (Shape s : shapes) {

            System.out.println(s.toString());
            System.out.println("Area: " + s.area());
            System.out.println("------------------------");
        }
    }
}

