package problem2;

public abstract class Shape {
    // Abstract methods - common interface for all shapes
    public abstract double area();
    public abstract double perimeter();
    
    // Common method - toString for display
    @Override
    public String toString() {
        return "Shape: Area=" + String.format("%.2f", area()) + 
               ", Perimeter=" + String.format("%.2f", perimeter());
    }
}
