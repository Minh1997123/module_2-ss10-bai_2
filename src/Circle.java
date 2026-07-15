public class Circle extends Shape {
    private double radius;
    public static double pi = 3.14;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        double area = radius * radius * pi;
        return area;
    }
}
