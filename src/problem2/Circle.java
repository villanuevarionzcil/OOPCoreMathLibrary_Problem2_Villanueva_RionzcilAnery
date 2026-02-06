package problem2;

public class Circle extends Shape {
    private double radius;  // Private - encapsulation
    
    // Constructor with validation
    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.radius = radius;
    }
    
    // Getter - controlled access
    public double getRadius() {
        return radius;
    }
    
    @Override
    public double area() {
        return Math.PI * getRadius() * getRadius();  // Uses getter
    }
    
    @Override
    public double perimeter() {
        return 2 * Math.PI * getRadius();
    }
}
