public class Circle extends Shape {


    private double radius;
    public Circle(double radius) {
        super(Math.PI * Math.pow(radius, 2));
        this.radius = radius;
    }
    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }

    int value=200;



}
