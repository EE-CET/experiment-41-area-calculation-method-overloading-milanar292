import java.util.Scanner;

public class AreaCalculator {
    
    // Circle
    float calculateArea(float radius) {
        return (float)(Math.PI * radius * radius);
    }

    // Rectangle
    float calculateArea(float length, float breadth) {
        return length * breadth;
    }

    // Triangle
    double calculateArea(double base, double height) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        AreaCalculator obj = new AreaCalculator();
        
        // Read inputs
        float radius = sc.nextFloat();
        float length = sc.nextFloat();
        float breadth = sc.nextFloat();
        double base = sc.nextDouble();
        double height = sc.nextDouble();
        
        // Calculate areas
        double circle = obj.calculateArea(radius);
        double rectangle = obj.calculateArea(length, breadth);
        double triangle = obj.calculateArea(base, height);
        
        // Print results (2 decimal places)
        System.out.printf("%.2f\n", circle);
        System.out.printf("%.2f\n", rectangle);
        System.out.printf("%.2f\n", triangle);
    }
}
