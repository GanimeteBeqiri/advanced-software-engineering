public class Triangle extends Shape {

    public double base;
    public double height;

    public Triangle(String color, double base, double height) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }

    @Override
    public double calculatePerimeter() {
        // Assuming an equilateral triangle for simplicity
        return 3 * base;
    }

}