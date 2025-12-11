//   ISP: Focused interfaces  
import java.lang.Math;

interface ILine {
    double length();
}

interface IShape {
    double perimeter();
}

//   SRP: Each class has one responsibility  

class Line implements ILine {
    private final Point p1;
    private final Point p2;

    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    @Override
    public double length() {
        double dx = p2.x - p1.x;
        double dy = p2.y - p1.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}

class Rectangle implements IShape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }
}

// LSP: Square does NOT extend Rectangle
class Square implements IShape {
    private final double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double perimeter() {
        return 4 * side;
    }
}

//   DIP: High-level logic depends on abstraction (IShape)  
class ShapeCalculator {
    public double calculatePerimeter(IShape shape) {
        return shape.perimeter();
    }
}

// SRP: Simple value object for points
class Point {
    public final double x;
    public final double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
}

//   MAIN EXECUTION  

public class Main {
    public static void main(String[] args) {
        Line line = new Line(new Point(0, 0), new Point(3, 4));
        Rectangle rectangle = new Rectangle(10, 5);
        Square square = new Square(6);

        ShapeCalculator calculator = new ShapeCalculator();

        System.out.println("SOLID Principles Demo (Java)");
        System.out.println("Line length (0,0 to 3,4): " + line.length());
        System.out.println("Rectangle perimeter (10 x 5): " + calculator.calculatePerimeter(rectangle));
        System.out.println("Square perimeter (side = 6): " + calculator.calculatePerimeter(square));
    }
}
