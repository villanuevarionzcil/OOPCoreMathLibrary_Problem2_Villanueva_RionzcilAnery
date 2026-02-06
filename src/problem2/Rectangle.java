package problem2;

public class Rectangle extends Shape {
    private double length;  // Private dimensions
    private double width;
    
    // Constructor with validation
    public Rectangle(double length, double width) {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }
        this.length = length;
        this.width = width;
    }
    
    // Getters - controlled access
    public double getLength() { return length; }
    public double getWidth() { return width; }
    
    @Override
    public double area() {
        return getLength() * getWidth();  // Uses getters
    }
    
    @Override
    public double perimeter() {
        return 2 * (getLength() + getWidth());
    }
}
