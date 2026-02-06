package problem2;

public class Problem2 {
    public static void main(String[] args) {
        // Test Circle
        Circle circle = new Circle(5);
        System.out.println("Circle r=5: " + circle);
        
        // Test Rectangle
        Rectangle rect = new Rectangle(4, 6);
        System.out.println("Rectangle 4x6: " + rect);
        
        // ENCAPSULATION TEST
        System.out.println("\n=== Encapsulation Test ===");
        System.out.println("Circle radius before: " + circle.getRadius());
        // circle.radius = 10;  // COMPILER ERROR!
        
        System.out.println("Circle: " + circle);
    }
}
